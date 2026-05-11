package org.j4di.visualisation.datasources.players;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.j4di.visualisation.rest.QueryRESTDataClient;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class DataGrid_PLAYERS_VIEW extends VerticalLayout {
    private static final Logger logger = Logger.getLogger(DataGrid_PLAYERS_VIEW.class.getName());

    private static final String REST_URL =
            "http://localhost:8090/DSA-SQL-JDBCService/rest/football/PlayersView";

    private final Grid<PLAYERS_VIEW> grid = new Grid<>(PLAYERS_VIEW.class, false);

    public DataGrid_PLAYERS_VIEW() {
        add(new H3("PLAYERS_VIEW"));

        grid.addColumn(PLAYERS_VIEW::playerApiId).setHeader("playerApiId").setAutoWidth(true);
        grid.addColumn(PLAYERS_VIEW::playerFifaApiId).setHeader("playerFifaApiId").setAutoWidth(true);
        grid.addColumn(PLAYERS_VIEW::playerName).setHeader("playerName").setAutoWidth(true);
        grid.addColumn(PLAYERS_VIEW::birthday).setHeader("birthday").setAutoWidth(true);
        grid.addColumn(PLAYERS_VIEW::height).setHeader("height").setAutoWidth(true);
        grid.addColumn(PLAYERS_VIEW::weight).setHeader("weight").setAutoWidth(true);

        grid.setSizeFull();
        setSizeFull();

        grid.setItems(loadData());
        add(grid);
        expand(grid);
    }

    private List<PLAYERS_VIEW> loadData() {
        try {
            String json = QueryRESTDataClient.getRESTDataDocument(REST_URL);
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(json, new TypeReference<List<PLAYERS_VIEW>>() {});
        } catch (Exception e) {
            logger.severe("Error loading PLAYERS_VIEW: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}