----------------------------------------------------------------------------------
-- DS2_ORACLE_SparkSQL_Views.sql
----------------------------------------------------------------------------------

USE default;

----------------------------------------------------------------------------------
-- 1. Get Data Source JSON Schema / raw response
----------------------------------------------------------------------------------

SELECT java_method(
    'org.spark.service.rest.QueryRESTDataService',
    'getRESTDataDocument',
    'http://localhost:8091/DSA-SQL-JPAService/rest/football/TeamAliasView'
) AS data;

SELECT schema_of_json('[
  {
    "sourceName": "Man United",
    "canonicalName": "Manchester United FC"
  }
]');

----------------------------------------------------------------------------------
-- 2. Create Remote View
----------------------------------------------------------------------------------

CREATE OR REPLACE VIEW team_alias_rest_view AS
WITH json_view AS (
    SELECT from_json(
        json_raw.data,
        'ARRAY<STRUCT<
            sourceName: STRING,
            canonicalName: STRING
        >>'
    ) AS array
    FROM (
        SELECT java_method(
            'org.spark.service.rest.QueryRESTDataService',
            'getRESTDataDocument',
            'http://localhost:8091/DSA-SQL-JPAService/rest/football/TeamAliasView'
        ) AS data
    ) json_raw
)
SELECT v.*
FROM json_view
LATERAL VIEW explode(json_view.array) AS v;

----------------------------------------------------------------------------------
-- 3. Test Remote View
----------------------------------------------------------------------------------

SELECT * FROM team_alias_rest_view;