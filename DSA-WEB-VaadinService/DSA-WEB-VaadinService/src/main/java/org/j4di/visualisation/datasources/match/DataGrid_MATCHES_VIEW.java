package org.j4di.visualisation.datasources.match;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.j4di.visualisation.rest.QueryRESTDataClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class DataGrid_MATCHES_VIEW extends VerticalLayout {
    private static final Logger logger = Logger.getLogger(DataGrid_MATCHES_VIEW.class.getName());

    private static final String REST_URL =
            "http://localhost:8093/DSA-NoSQL-MongoDBService/rest/football/MatchesView";

    private final Grid<MATCHES_VIEW> grid = new Grid<>(MATCHES_VIEW.class, false);

    public DataGrid_MATCHES_VIEW() {
        add(new H3("MATCHES_VIEW"));

        grid.addColumn(MATCHES_VIEW::round).setHeader("round").setAutoWidth(true);
        grid.addColumn(MATCHES_VIEW::date).setHeader("date").setAutoWidth(true);
        grid.addColumn(MATCHES_VIEW::time).setHeader("time").setAutoWidth(true);
        grid.addColumn(MATCHES_VIEW::team1).setHeader("team1").setAutoWidth(true);
        grid.addColumn(MATCHES_VIEW::team2).setHeader("team2").setAutoWidth(true);

        grid.setSizeFull();
        setSizeFull();

        grid.setItems(loadData());
        add(grid);
        expand(grid);
    }

    private List<MATCHES_VIEW> loadData() {
        try {
            String json = QueryRESTDataClient.getRESTDataDocument(REST_URL);
            ObjectMapper mapper = new ObjectMapper();

            List<Map<String, Object>> rawList = mapper.readValue(
                    json, new TypeReference<List<Map<String, Object>>>() {}
            );

            List<MATCHES_VIEW> result = new ArrayList<>();
            for (Map<String, Object> row : rawList) {
                result.add(new MATCHES_VIEW(
                        stringValue(row.get("round")),
                        stringValue(row.get("date")),
                        stringValue(row.get("time")),
                        stringValue(row.get("team1")),
                        stringValue(row.get("team2"))
                ));
            }

            return result;
        } catch (Exception e) {
            logger.severe("Error loading MATCHES_VIEW: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    private String stringValue(Object value) {
        return value == null ? null : value.toString();
    }
}