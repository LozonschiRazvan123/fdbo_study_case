package org.j4di.visualisation.datasources.teams;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.j4di.visualisation.rest.QueryRESTDataClient;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class DataGrid_TEAMS_VIEW extends VerticalLayout {
    private static final Logger logger = Logger.getLogger(DataGrid_TEAMS_VIEW.class.getName());

    private static final String REST_URL =
            "http://localhost:8090/DSA-SQL-JDBCService/rest/football/TeamsView";

    private final Grid<TEAMS_VIEW> grid = new Grid<>(TEAMS_VIEW.class, false);

    public DataGrid_TEAMS_VIEW() {
        add(new H3("TEAMS_VIEW"));

        grid.addColumn(TEAMS_VIEW::teamApiId).setHeader("teamApiId").setAutoWidth(true);
        grid.addColumn(TEAMS_VIEW::teamFifaApiId).setHeader("teamFifaApiId").setAutoWidth(true);
        grid.addColumn(TEAMS_VIEW::teamLongName).setHeader("teamLongName").setAutoWidth(true);
        grid.addColumn(TEAMS_VIEW::teamShortName).setHeader("teamShortName").setAutoWidth(true);

        grid.setSizeFull();
        setSizeFull();

        grid.setItems(loadData());
        add(grid);
        expand(grid);
    }

    private List<TEAMS_VIEW> loadData() {
        try {
            String json = QueryRESTDataClient.getRESTDataDocument(REST_URL);
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(json, new TypeReference<List<TEAMS_VIEW>>() {});
        } catch (Exception e) {
            logger.severe("Error loading TEAMS_VIEW: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}