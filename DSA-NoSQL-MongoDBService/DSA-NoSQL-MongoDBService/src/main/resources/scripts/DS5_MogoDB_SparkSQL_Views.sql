----------------------------------------------------------------------------------
-- DS5_MongoDB_SparkSQL_Views.sql
----------------------------------------------------------------------------------

USE default;

----------------------------------------------------------------------------------
-- 1. Get Data Source JSON Schema / raw response
----------------------------------------------------------------------------------

SELECT java_method(
    'org.spark.service.rest.QueryRESTDataService',
    'getRESTDataDocument',
    'http://localhost:8093/DSA-NoSQL-MongoDBService/rest/football/MatchesView'
) AS data;

SELECT schema_of_json('[
  {
    "round":"Matchday 1",
    "date":"2025-08-15",
    "time":"20:00",
    "team1":"Liverpool FC",
    "team2":"Chelsea FC",
    "score":{
      "ht":[1,0],
      "ft":[2,1]
    }
  }
]');

----------------------------------------------------------------------------------
-- 2. Create Remote View
----------------------------------------------------------------------------------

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

----------------------------------------------------------------------------------
-- 3. Test Remote View
----------------------------------------------------------------------------------

SELECT * FROM matches_rest_view;