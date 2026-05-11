package org.j4di.visualisation.datasources.team_aliases;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.j4di.visualisation.rest.QueryRESTDataClient;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class DataGrid_TEAM_ALIASES_VIEW extends VerticalLayout {
    private static final Logger logger = Logger.getLogger(DataGrid_TEAM_ALIASES_VIEW.class.getName());

    private static final String REST_URL =
            "http://localhost:8091/DSA_SQL_JPAService/rest/football/TeamAliasView";

    private final Grid<TEAM_ALIASES_VIEW> grid = new Grid<>(TEAM_ALIASES_VIEW.class, false);

    public DataGrid_TEAM_ALIASES_VIEW() {
        add(new H3("TEAM_ALIASES_VIEW"));

        grid.addColumn(TEAM_ALIASES_VIEW::sourceName).setHeader("sourceName").setAutoWidth(true);
        grid.addColumn(TEAM_ALIASES_VIEW::canonicalName).setHeader("canonicalName").setAutoWidth(true);

        grid.setSizeFull();
        setSizeFull();

        grid.setItems(loadData());
        add(grid);
        expand(grid);
    }

    private List<TEAM_ALIASES_VIEW> loadData() {
        try {
            String json = QueryRESTDataClient.getRESTDataDocument(REST_URL);
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(json, new TypeReference<List<TEAM_ALIASES_VIEW>>() {});
        } catch (Exception e) {
            logger.severe("Error loading TEAM_ALIASES_VIEW: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}