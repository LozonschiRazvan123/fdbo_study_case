----------------------------------------------------------------------------------
-- DS7_SparkSQL_Views_from_REST.sql
----------------------------------------------------------------------------------

USE default;

----------------------------------------------------------------------------------
-- 1. TEAMS from REST (DSA-SQL-JDBCService)
----------------------------------------------------------------------------------

SELECT java_method(
    'org.spark.service.rest.QueryRESTDataService',
    'getRESTDataDocument',
    'http://localhost:8090/DSA-SQL-JDBCService/rest/football/TeamsView'
) AS data;

CREATE OR REPLACE VIEW teams_rest_view AS
WITH json_view AS (
    SELECT from_json(
        json_raw.data,
        'ARRAY<STRUCT<
            teamApiId:BIGINT,
            teamFifaApiId:BIGINT,
            teamLongName:STRING,
            teamShortName:STRING
        >>'
    ) AS array
    FROM (
        SELECT java_method(
            'org.spark.service.rest.QueryRESTDataService',
            'getRESTDataDocument',
            'http://localhost:8090/DSA-SQL-JDBCService/rest/football/TeamsView'
        ) AS data
    ) json_raw
)
SELECT v.*
FROM json_view
LATERAL VIEW explode(json_view.array) AS v;

SELECT * FROM teams_rest_view;


----------------------------------------------------------------------------------
-- 2. PLAYERS from REST (DSA-SQL-JPAService)
----------------------------------------------------------------------------------

SELECT java_method(
    'org.spark.service.rest.QueryRESTDataService',
    'getRESTDataDocument',
    'http://localhost:8091/DSA-SQL-JPAService/rest/football/PlayersView'
) AS data;

CREATE OR REPLACE VIEW players_rest_view AS
WITH json_view AS (
    SELECT from_json(
        json_raw.data,
        'ARRAY<STRUCT<
            playerApiId:BIGINT,
            playerFifaApiId:BIGINT,
            playerName:STRING,
            birthday:STRING,
            height:DOUBLE,
            weight:DOUBLE
        >>'
    ) AS array
    FROM (
        SELECT java_method(
            'org.spark.service.rest.QueryRESTDataService',
            'getRESTDataDocument',
            'http://localhost:8091/DSA-SQL-JPAService/rest/football/PlayersView'
        ) AS data
    ) json_raw
)
SELECT v.*
FROM json_view
LATERAL VIEW explode(json_view.array) AS v;

SELECT * FROM players_rest_view;


----------------------------------------------------------------------------------
-- 3. MATCHES from REST (DSA-NoSQL-MongoDBService)
----------------------------------------------------------------------------------

SELECT java_method(
    'org.spark.service.rest.QueryRESTDataService',
    'getRESTDataDocument',
    'http://localhost:8093/DSA-NoSQL-MongoDBService/rest/football/MatchesView'
) AS data;

CREATE OR REPLACE VIEW matches_rest_view AS
WITH json_view AS (
    SELECT from_json(
        json_raw.data,
        'ARRAY<STRUCT<
            round:STRING,
            date:STRING,
            time:STRING,
            team1:STRING,
            team2:STRING,
            score:STRUCT<
                ht:ARRAY<INT>,
                ft:ARRAY<INT>
            >
        >>'
    ) AS array
    FROM (
        SELECT java_method(
            'org.spark.service.rest.QueryRESTDataService',
            'getRESTDataDocument',
            'http://localhost:8093/DSA-NoSQL-MongoDBService/rest/football/MatchesView'
        ) AS data
    ) json_raw
)
SELECT v.*
FROM json_view
LATERAL VIEW explode(json_view.array) AS v;

SELECT * FROM matches_rest_view;