package org.j4di.visualisation.olap.fact.views.teammatches;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.j4di.visualisation.rest.QueryRESTDataClient;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class DataGrid_FB_FACT_TEAM_MATCHES extends VerticalLayout {
    private static final Logger logger = Logger.getLogger(DataGrid_FB_FACT_TEAM_MATCHES.class.getName());

    private static final String REST_URL =
            "http://localhost:8096/DSA-WEB-RESTService/rest/football/fb_fact_team_matches";

    private final Grid<FB_FACT_TEAM_MATCHES> grid = new Grid<>(FB_FACT_TEAM_MATCHES.class, false);

    public DataGrid_FB_FACT_TEAM_MATCHES() {
        setSizeFull();

        grid.addColumn(FB_FACT_TEAM_MATCHES::getMatchDate).setHeader("matchDate").setAutoWidth(true);
        grid.addColumn(FB_FACT_TEAM_MATCHES::getRound).setHeader("round").setAutoWidth(true);
        grid.addColumn(FB_FACT_TEAM_MATCHES::getTeamName).setHeader("teamName").setAutoWidth(true);
        grid.addColumn(FB_FACT_TEAM_MATCHES::getOpponent).setHeader("opponent").setAutoWidth(true);
        grid.addColumn(FB_FACT_TEAM_MATCHES::getVenue).setHeader("venue").setAutoWidth(true);
        grid.addColumn(FB_FACT_TEAM_MATCHES::getGoalsFor).setHeader("goalsFor").setAutoWidth(true);
        grid.addColumn(FB_FACT_TEAM_MATCHES::getGoalsAgainst).setHeader("goalsAgainst").setAutoWidth(true);
        grid.addColumn(FB_FACT_TEAM_MATCHES::getPoints).setHeader("points").setAutoWidth(true);
        grid.addColumn(FB_FACT_TEAM_MATCHES::getTeamResult).setHeader("teamResult").setAutoWidth(true);
        grid.addColumn(FB_FACT_TEAM_MATCHES::getMatchState).setHeader("matchState").setAutoWidth(true);

        grid.setSizeFull();
        grid.setItems(loadData());

        add(grid);
    }

    private List<FB_FACT_TEAM_MATCHES> loadData() {
        try {
            String json = QueryRESTDataClient.getRESTDataDocument(REST_URL);
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(json, new TypeReference<List<FB_FACT_TEAM_MATCHES>>() {});
        } catch (Exception e) {
            logger.severe("Eroare la încărcarea FB_FACT_TEAM_MATCHES: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}