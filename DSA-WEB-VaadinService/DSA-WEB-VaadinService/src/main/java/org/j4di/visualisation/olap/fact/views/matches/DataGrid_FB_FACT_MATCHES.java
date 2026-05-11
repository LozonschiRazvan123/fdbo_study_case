package org.j4di.visualisation.olap.fact.views.matches;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.j4di.visualisation.rest.QueryRESTDataClient;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class DataGrid_FB_FACT_MATCHES extends VerticalLayout {
    private static final Logger logger = Logger.getLogger(DataGrid_FB_FACT_MATCHES.class.getName());

    private static final String REST_URL =
            "http://localhost:8096/DSA-WEB-RESTService/rest/football/fb_fact_matches";

    private final Grid<FB_FACT_MATCHES> grid = new Grid<>(FB_FACT_MATCHES.class, false);

    public DataGrid_FB_FACT_MATCHES() {
        setSizeFull();

        grid.addColumn(FB_FACT_MATCHES::getRound).setHeader("round").setAutoWidth(true);
        grid.addColumn(FB_FACT_MATCHES::getMatchDate).setHeader("matchDate").setAutoWidth(true);
        grid.addColumn(FB_FACT_MATCHES::getMatchTime).setHeader("matchTime").setAutoWidth(true);
        grid.addColumn(FB_FACT_MATCHES::getHomeTeam).setHeader("homeTeam").setAutoWidth(true);
        grid.addColumn(FB_FACT_MATCHES::getAwayTeam).setHeader("awayTeam").setAutoWidth(true);
        grid.addColumn(FB_FACT_MATCHES::getHtHome).setHeader("htHome").setAutoWidth(true);
        grid.addColumn(FB_FACT_MATCHES::getHtAway).setHeader("htAway").setAutoWidth(true);
        grid.addColumn(FB_FACT_MATCHES::getFtHome).setHeader("ftHome").setAutoWidth(true);
        grid.addColumn(FB_FACT_MATCHES::getFtAway).setHeader("ftAway").setAutoWidth(true);
        grid.addColumn(FB_FACT_MATCHES::getTotalGoals).setHeader("totalGoals").setAutoWidth(true);
        grid.addColumn(FB_FACT_MATCHES::getResult).setHeader("result").setAutoWidth(true);
        grid.addColumn(FB_FACT_MATCHES::getMatchState).setHeader("matchState").setAutoWidth(true);

        grid.setSizeFull();
        grid.setItems(loadData());

        add(grid);
    }

    private List<FB_FACT_MATCHES> loadData() {
        try {
            String json = QueryRESTDataClient.getRESTDataDocument(REST_URL);
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(json, new TypeReference<List<FB_FACT_MATCHES>>() {});
        } catch (Exception e) {
            logger.severe("Eroare la încărcarea FB_FACT_MATCHES: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}