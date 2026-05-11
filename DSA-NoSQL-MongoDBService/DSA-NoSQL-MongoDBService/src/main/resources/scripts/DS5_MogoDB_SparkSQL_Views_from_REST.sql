----------------------------------------------------------------------------------
-- DS5_MongoDB_SparkSQL_Views.sql
----------------------------------------------------------------------------------

USE default;

----------------------------------------------------------------------------------
-- 1. Create JSON View
----------------------------------------------------------------------------------

SELECT java_method(
    'org.spark.service.rest.RESTEnabledSQLService',
    'createJSONViewFromREST',
    'MATCHES_JSON_VIEW',
    'http://localhost:8093/DSA-NoSQL-MongoDBService/rest/football/MatchesView'
);

SELECT * FROM MATCHES_JSON_VIEW;

----------------------------------------------------------------------------------
-- 2. Create Remote View
----------------------------------------------------------------------------------

CREATE OR REPLACE VIEW matches_rest_view AS
SELECT v.*
FROM MATCHES_JSON_VIEW AS json_view
LATERAL VIEW explode(json_view.array) AS v;

----------------------------------------------------------------------------------
-- 3. Test Remote View
----------------------------------------------------------------------------------

SELECT * FROM matches_rest_view;