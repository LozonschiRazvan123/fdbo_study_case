package org.j4di.visualisation.olap.analytical.views.calendar;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.j4di.visualisation.rest.QueryRESTDataClient;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class DataGrid_OLAP_FB_MATCHES_BY_CALENDAR extends VerticalLayout {
    private static final Logger logger = Logger.getLogger(DataGrid_OLAP_FB_MATCHES_BY_CALENDAR.class.getName());

    private final Grid<OLAP_FB_MATCHES_BY_CALENDAR> grid = new Grid<>(OLAP_FB_MATCHES_BY_CALENDAR.class, false);

    public DataGrid_OLAP_FB_MATCHES_BY_CALENDAR() {
        setSizeFull();
        configureGrid();
        add(grid);
        loadData();
    }

    private void configureGrid() {
        grid.addColumn(OLAP_FB_MATCHES_BY_CALENDAR::getYearVal).setHeader("Year").setAutoWidth(true);
        grid.addColumn(OLAP_FB_MATCHES_BY_CALENDAR::getMonthVal).setHeader("Month").setAutoWidth(true);
        grid.addColumn(OLAP_FB_MATCHES_BY_CALENDAR::getDayVal).setHeader("Day").setAutoWidth(true);
        grid.addColumn(OLAP_FB_MATCHES_BY_CALENDAR::getNoMatches).setHeader("No Matches").setAutoWidth(true);
        grid.addColumn(OLAP_FB_MATCHES_BY_CALENDAR::getTotalGoals).setHeader("Total Goals").setAutoWidth(true);

        grid.setSizeFull();
    }

    private void loadData() {
        try {
            String url = "http://localhost:8096/DSA-WEB-RESTService/rest/football/olap_calendar";
            String json = QueryRESTDataClient.getRESTDataDocument(url);

            ObjectMapper mapper = new ObjectMapper();
            List<OLAP_FB_MATCHES_BY_CALENDAR> rows = mapper.readValue(
                    json,
                    new TypeReference<List<OLAP_FB_MATCHES_BY_CALENDAR>>() {}
            );

            grid.setItems(rows);
        } catch (Exception e) {
            logger.severe("Error loading OLAP calendar: " + e.getMessage());
            grid.setItems(new ArrayList<>());
        }
    }
}