--------------------------------------------------------------------------------
-- DS1_PostgreSQL_SparkSQL_Views_from_REST.sql
--------------------------------------------------------------------------------

USE default;

--------------------------------------------------------------------------------
-- 1. TEAMS JSON VIEW
--------------------------------------------------------------------------------

SELECT java_method(
    'org.spark.service.rest.RESTEnabledSQLService',
    'createJSONViewFromREST',
    'TEAMS_JSON_VIEW',
    'http://localhost:8090/DSA-SQL-JDBCService/rest/football/TeamsView'
);

SELECT * FROM TEAMS_JSON_VIEW;

CREATE OR REPLACE VIEW teams_rest_view AS
SELECT v.*
FROM TEAMS_JSON_VIEW AS json_view
LATERAL VIEW explode(json_view.array) AS v;

SELECT * FROM teams_rest_view;


--------------------------------------------------------------------------------
-- 2. PLAYERS JSON VIEW
--------------------------------------------------------------------------------

SELECT java_method(
    'org.spark.service.rest.RESTEnabledSQLService',
    'createJSONViewFromREST',
    'PLAYERS_JSON_VIEW',
    'http://localhost:8090/DSA-SQL-JDBCService/rest/football/PlayersView'
);

SELECT * FROM PLAYERS_JSON_VIEW;

CREATE OR REPLACE VIEW players_rest_view AS
SELECT v.*
FROM PLAYERS_JSON_VIEW AS json_view
LATERAL VIEW explode(json_view.array) AS v;

SELECT * FROM players_rest_view;