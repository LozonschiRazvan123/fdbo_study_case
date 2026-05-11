--------------------------------------------------------------------------------
-- DS1_PostgreSQL_SparkSQL_Views.sql
--------------------------------------------------------------------------------

USE default;

--------------------------------------------------------------------------------
-- 1. TEAMS from REST (DSA-SQL-JDBCService)
--------------------------------------------------------------------------------

SELECT java_method(
    'org.spark.service.rest.QueryRESTDataService',
    'getRESTDataDocument',
    'http://localhost:8090/DSA-SQL-JDBCService/rest/football/TeamsView'
) AS data;

SELECT schema_of_json('[
  {
    "teamApiId": 1,
    "teamFifaApiId": 10,
    "teamLongName": "Liverpool FC",
    "teamShortName": "LIV"
  }
]');

CREATE OR REPLACE VIEW teams_rest_view AS
WITH json_view AS (
    SELECT from_json(
        json_raw.data,
        'ARRAY<STRUCT<
            teamApiId: BIGINT,
            teamFifaApiId: BIGINT,
            teamLongName: STRING,
            teamShortName: STRING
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


--------------------------------------------------------------------------------
-- 2. PLAYERS from REST (DSA-SQL-JDBCService)
--------------------------------------------------------------------------------

SELECT java_method(
    'org.spark.service.rest.QueryRESTDataService',
    'getRESTDataDocument',
    'http://localhost:8090/DSA-SQL-JDBCService/rest/football/PlayersView'
) AS data;

SELECT schema_of_json('[
  {
    "playerApiId": 30829,
    "playerFifaApiId": 39890,
    "playerName": "Wayne Rooney",
    "birthday": "1985-10-24 00:00:00",
    "height": 176.0,
    "weight": 83.0
  }
]');

CREATE OR REPLACE VIEW players_rest_view AS
WITH json_view AS (
    SELECT from_json(
        json_raw.data,
        'ARRAY<STRUCT<
            playerApiId: BIGINT,
            playerFifaApiId: BIGINT,
            playerName: STRING,
            birthday: STRING,
            height: DOUBLE,
            weight: DOUBLE
        >>'
    ) AS array
    FROM (
        SELECT java_method(
            'org.spark.service.rest.QueryRESTDataService',
            'getRESTDataDocument',
            'http://localhost:8090/DSA-SQL-JDBCService/rest/football/PlayersView'
        ) AS data
    ) json_raw
)
SELECT v.*
FROM json_view
LATERAL VIEW explode(json_view.array) AS v;

SELECT * FROM players_rest_view;