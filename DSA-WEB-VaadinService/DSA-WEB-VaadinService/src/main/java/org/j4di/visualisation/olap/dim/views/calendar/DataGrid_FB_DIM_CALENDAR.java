package org.j4di.visualisation.olap.dim.views.calendar;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.j4di.visualisation.rest.QueryRESTDataClient;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class DataGrid_FB_DIM_CALENDAR extends VerticalLayout {
    private static final Logger logger = Logger.getLogger(DataGrid_FB_DIM_CALENDAR.class.getName());

    private static final String REST_URL =
            "http://localhost:8096/DSA-WEB-RESTService/rest/football/fb_dim_calendar";

    private final Grid<FB_DIM_CALENDAR> grid = new Grid<>(FB_DIM_CALENDAR.class, false);

    public DataGrid_FB_DIM_CALENDAR() {
        setSizeFull();

        grid.addColumn(FB_DIM_CALENDAR::getDayVal).setHeader("dayVal").setAutoWidth(true);
        grid.addColumn(FB_DIM_CALENDAR::getYearVal).setHeader("yearVal").setAutoWidth(true);
        grid.addColumn(FB_DIM_CALENDAR::getMonthVal).setHeader("monthVal").setAutoWidth(true);
        grid.addColumn(FB_DIM_CALENDAR::getYearMonth).setHeader("yearMonth").setAutoWidth(true);

        grid.setSizeFull();
        grid.setItems(loadData());

        add(grid);
    }

    private List<FB_DIM_CALENDAR> loadData() {
        try {
            String json = QueryRESTDataClient.getRESTDataDocument(REST_URL);
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(json, new TypeReference<List<FB_DIM_CALENDAR>>() {});
        } catch (Exception e) {
            logger.severe("Eroare la încărcarea FB_DIM_CALENDAR: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}