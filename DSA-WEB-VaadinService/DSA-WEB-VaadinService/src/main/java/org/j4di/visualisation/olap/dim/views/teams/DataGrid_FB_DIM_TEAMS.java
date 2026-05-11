package org.j4di.visualisation.olap.dim.views.teams;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.j4di.visualisation.rest.QueryRESTDataClient;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class DataGrid_FB_DIM_TEAMS extends VerticalLayout {
    private static final Logger logger = Logger.getLogger(DataGrid_FB_DIM_TEAMS.class.getName());

    private static final String REST_URL =
            "http://localhost:8096/DSA-WEB-RESTService/rest/football/fb_dim_teams";

    private final Grid<FB_DIM_TEAMS> grid = new Grid<>(FB_DIM_TEAMS.class, false);

    public DataGrid_FB_DIM_TEAMS() {
        setSizeFull();

        grid.addColumn(FB_DIM_TEAMS::getTeamApiId).setHeader("teamApiId").setAutoWidth(true);
        grid.addColumn(FB_DIM_TEAMS::getTeamFifaApiId).setHeader("teamFifaApiId").setAutoWidth(true);
        grid.addColumn(FB_DIM_TEAMS::getTeamLongName).setHeader("teamLongName").setAutoWidth(true);
        grid.addColumn(FB_DIM_TEAMS::getTeamShortName).setHeader("teamShortName").setAutoWidth(true);
        grid.addColumn(FB_DIM_TEAMS::getTeamNameNorm).setHeader("teamNameNorm").setAutoWidth(true);

        grid.setSizeFull();
        grid.setItems(loadData());

        add(grid);
    }

    private List<FB_DIM_TEAMS> loadData() {
        try {
            String json = QueryRESTDataClient.getRESTDataDocument(REST_URL);

            ObjectMapper mapper = new ObjectMapper();

            return mapper.readValue(json, new TypeReference<List<FB_DIM_TEAMS>>() {});
        } catch (Exception e) {
            logger.severe("Eroare la încărcarea FB_DIM_TEAMS: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}