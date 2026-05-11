package org.j4di.visualisation.olap.fact.views.aggteammmonth;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.j4di.visualisation.rest.QueryRESTDataClient;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class DataGrid_FB_AGG_TEAM_MONTH extends VerticalLayout {
    private static final Logger logger = Logger.getLogger(DataGrid_FB_AGG_TEAM_MONTH.class.getName());

    private static final String REST_URL =
            "http://localhost:8096/DSA-WEB-RESTService/rest/football/fb_agg_team_month";

    private final Grid<FB_AGG_TEAM_MONTH> grid = new Grid<>(FB_AGG_TEAM_MONTH.class, false);

    public DataGrid_FB_AGG_TEAM_MONTH() {
        setSizeFull();

        grid.addColumn(FB_AGG_TEAM_MONTH::getTeamName).setHeader("teamName").setAutoWidth(true);
        grid.addColumn(FB_AGG_TEAM_MONTH::getYearVal).setHeader("yearVal").setAutoWidth(true);
        grid.addColumn(FB_AGG_TEAM_MONTH::getMonthVal).setHeader("monthVal").setAutoWidth(true);
        grid.addColumn(FB_AGG_TEAM_MONTH::getMatchesPlayed).setHeader("matchesPlayed").setAutoWidth(true);
        grid.addColumn(FB_AGG_TEAM_MONTH::getGoalsFor).setHeader("goalsFor").setAutoWidth(true);
        grid.addColumn(FB_AGG_TEAM_MONTH::getGoalsAgainst).setHeader("goalsAgainst").setAutoWidth(true);
        grid.addColumn(FB_AGG_TEAM_MONTH::getPoints).setHeader("points").setAutoWidth(true);

        grid.setSizeFull();
        grid.setItems(loadData());

        add(grid);
    }

    private List<FB_AGG_TEAM_MONTH> loadData() {
        try {
            String json = QueryRESTDataClient.getRESTDataDocument(REST_URL);
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(json, new TypeReference<List<FB_AGG_TEAM_MONTH>>() {});
        } catch (Exception e) {
            logger.severe("Eroare la încărcarea FB_AGG_TEAM_MONTH: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}