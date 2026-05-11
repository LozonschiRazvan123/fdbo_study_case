SELECT java_method(
    'org.spark.service.rest.QueryRESTDataService',
    'getRESTDataDocument',
    'http://localhost:8097/DSA-DOC-CSVService/rest/TeamAliasView'
) AS data;

CREATE OR REPLACE VIEW team_alias_rest_view AS
WITH json_view AS (
    SELECT from_json(
        json_raw.data,
        'ARRAY<STRUCT<sourceName:STRING,canonicalName:STRING>>'
    ) AS array
    FROM (
        SELECT java_method(
            'org.spark.service.rest.QueryRESTDataService',
            'getRESTDataDocument',
            'http://localhost:8097/DSA-DOC-CSVService/rest/TeamAliasView'
        ) AS data
    ) json_raw
)
SELECT v.*
FROM json_view
LATERAL VIEW explode(json_view.array) AS v;

SELECT * FROM team_alias_rest_view;