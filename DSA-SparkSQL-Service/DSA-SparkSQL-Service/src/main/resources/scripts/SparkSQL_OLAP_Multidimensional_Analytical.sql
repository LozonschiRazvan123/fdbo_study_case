----------------------------------------------------------------------------------
-- SparkSQL_OLAP_Multidimensional_Analytical.sql
----------------------------------------------------------------------------------

USE default;

----------------------------------------------------------------------------------
-- Preparing / source checks
----------------------------------------------------------------------------------

SELECT * FROM teams_rest_view;
SELECT * FROM players_rest_view;
SELECT * FROM team_alias_rest_view;
SELECT * FROM matches_rest_view;

----------------------------------------------------------------------------------
-- Dimensions
----------------------------------------------------------------------------------

CREATE OR REPLACE VIEW fb_dim_calendar AS
SELECT DISTINCT
    to_date(date) AS day_val,
    year(to_date(date)) AS year_val,
    month(to_date(date)) AS month_val,
    date_format(to_date(date), 'yyyy-MM') AS year_month
FROM matches_rest_view;

SELECT * FROM fb_dim_calendar;


CREATE OR REPLACE VIEW fb_dim_teams AS
SELECT DISTINCT
    teamApiId,
    teamFifaApiId,
    teamLongName,
    teamShortName,
    upper(regexp_replace(teamLongName, ' FC$', '')) AS team_name_norm
FROM teams_rest_view;

SELECT * FROM fb_dim_teams;


CREATE OR REPLACE VIEW fb_dim_round AS
SELECT DISTINCT
    round,
    CAST(regexp_extract(round, '[0-9]+', 0) AS INT) AS round_no
FROM matches_rest_view;

SELECT * FROM fb_dim_round;

----------------------------------------------------------------------------------
-- Facts
----------------------------------------------------------------------------------

CREATE OR REPLACE VIEW fb_fact_matches AS
SELECT
    round,
    to_date(date) AS match_date,
    time AS match_time,
    team1 AS home_team,
    team2 AS away_team,
    score.ht[0] AS ht_home,
    score.ht[1] AS ht_away,
    score.ft[0] AS ft_home,
    score.ft[1] AS ft_away,
    coalesce(score.ft[0], 0) + coalesce(score.ft[1], 0) AS total_goals,
    CASE
        WHEN score.ft IS NULL THEN NULL
        WHEN score.ft[0] > score.ft[1] THEN 'Home Win'
        WHEN score.ft[0] < score.ft[1] THEN 'Away Win'
        ELSE 'Draw'
    END AS result,
    CASE
        WHEN score.ft IS NOT NULL THEN 'played'
        ELSE 'scheduled'
    END AS match_state
FROM matches_rest_view;

SELECT * FROM fb_fact_matches;


CREATE OR REPLACE VIEW fb_fact_team_matches AS
SELECT
    match_date,
    round,
    home_team AS team_name,
    away_team AS opponent,
    'HOME' AS venue,
    ft_home AS goals_for,
    ft_away AS goals_against,
    CASE
        WHEN ft_home IS NULL OR ft_away IS NULL THEN 0
        WHEN ft_home > ft_away THEN 3
        WHEN ft_home = ft_away THEN 1
        ELSE 0
    END AS points,
    CASE
        WHEN ft_home IS NULL OR ft_away IS NULL THEN NULL
        WHEN ft_home > ft_away THEN 'Win'
        WHEN ft_home = ft_away THEN 'Draw'
        ELSE 'Loss'
    END AS team_result,
    match_state
FROM fb_fact_matches

UNION ALL

SELECT
    match_date,
    round,
    away_team AS team_name,
    home_team AS opponent,
    'AWAY' AS venue,
    ft_away AS goals_for,
    ft_home AS goals_against,
    CASE
        WHEN ft_home IS NULL OR ft_away IS NULL THEN 0
        WHEN ft_away > ft_home THEN 3
        WHEN ft_home = ft_away THEN 1
        ELSE 0
    END AS points,
    CASE
        WHEN ft_home IS NULL OR ft_away IS NULL THEN NULL
        WHEN ft_away > ft_home THEN 'Win'
        WHEN ft_home = ft_away THEN 'Draw'
        ELSE 'Loss'
    END AS team_result,
    match_state
FROM fb_fact_matches;

SELECT * FROM fb_fact_team_matches;

----------------------------------------------------------------------------------
-- Helper / mapped views
----------------------------------------------------------------------------------

CREATE OR REPLACE VIEW fb_matches_mapped AS
SELECT
    f.match_date,
    f.match_time,
    f.round,
    f.home_team,
    f.away_team,
    f.ht_home,
    f.ht_away,
    f.ft_home,
    f.ft_away,
    f.total_goals,
    f.result,
    f.match_state,
    th.teamApiId AS home_team_api_id,
    th.teamLongName AS home_team_pg,
    ta.teamApiId AS away_team_api_id,
    ta.teamLongName AS away_team_pg
FROM fb_fact_matches f
LEFT JOIN (
    SELECT
        upper(sourceName) AS source_name,
        upper(canonicalName) AS canonical_name
    FROM team_alias_rest_view
) ah
    ON upper(f.home_team) = ah.source_name
LEFT JOIN (
    SELECT
        upper(sourceName) AS source_name,
        upper(canonicalName) AS canonical_name
    FROM team_alias_rest_view
) aa
    ON upper(f.away_team) = aa.source_name
LEFT JOIN fb_dim_teams th
    ON th.team_name_norm = coalesce(ah.canonical_name, upper(regexp_replace(f.home_team, ' FC$', '')))
LEFT JOIN fb_dim_teams ta
    ON ta.team_name_norm = coalesce(aa.canonical_name, upper(regexp_replace(f.away_team, ' FC$', '')));

SELECT * FROM fb_matches_mapped;

----------------------------------------------------------------------------------
-- Analytical / Aggregate Views
----------------------------------------------------------------------------------

CREATE OR REPLACE VIEW fb_agg_team_month AS
SELECT
    team_name,
    year(match_date) AS year_val,
    month(match_date) AS month_val,
    count(*) AS matches_played,
    sum(goals_for) AS goals_for,
    sum(goals_against) AS goals_against,
    sum(points) AS points
FROM fb_fact_team_matches
WHERE match_state = 'played'
GROUP BY
    team_name,
    year(match_date),
    month(match_date);

SELECT * FROM fb_agg_team_month;


CREATE OR REPLACE VIEW fb_round_stats AS
SELECT
    r.round AS round,
    count(*) AS no_matches,
    sum(f.total_goals) AS total_goals
FROM fb_fact_matches f
JOIN fb_dim_round r
    ON f.round = r.round
WHERE f.match_state = 'played'
GROUP BY r.round
ORDER BY r.round;

SELECT * FROM fb_round_stats;