----------------------------------------------------------------------------------
-- DS2_ORACLE_SparkSQL_Views_from_REST.sql
----------------------------------------------------------------------------------

USE default;

----------------------------------------------------------------------------------
-- 1. Create JSON View from REST
----------------------------------------------------------------------------------

SELECT java_method(
    'org.spark.service.rest.RESTEnabledSQLService',
    'createJSONViewFromREST',
    'TEAM_ALIAS_JSON_VIEW',
    'http://localhost:8091/DSA-SQL-JPAService/rest/football/TeamAliasView'
);

SELECT * FROM TEAM_ALIAS_JSON_VIEW;

----------------------------------------------------------------------------------
-- 2. Create Remote View
----------------------------------------------------------------------------------

CREATE OR REPLACE VIEW team_alias_rest_view AS
SELECT v.*
FROM TEAM_ALIAS_JSON_VIEW AS json_view
LATERAL VIEW explode(json_view.array) AS v;

----------------------------------------------------------------------------------
-- 3. Test Remote View
----------------------------------------------------------------------------------

SELECT * FROM team_alias_rest_view;