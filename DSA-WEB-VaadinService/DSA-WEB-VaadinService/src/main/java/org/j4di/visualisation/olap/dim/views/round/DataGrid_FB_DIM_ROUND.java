package org.j4di.visualisation.olap.dim.views.round;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.j4di.visualisation.rest.QueryRESTDataClient;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Logger;

public class DataGrid_FB_DIM_ROUND extends VerticalLayout {
    private static final Logger logger = Logger.getLogger(DataGrid_FB_DIM_ROUND.class.getName());

    private static final String REST_URL =
            "http://localhost:8096/DSA-WEB-RESTService/rest/football/fb_dim_round";

    private final Grid<FB_DIM_ROUND> grid = new Grid<>(FB_DIM_ROUND.class, false);

    public DataGrid_FB_DIM_ROUND() {
        setSizeFull();

        grid.addColumn(FB_DIM_ROUND::getRound).setHeader("round").setAutoWidth(true);
        grid.addColumn(FB_DIM_ROUND::getRoundNo).setHeader("roundNo").setAutoWidth(true);

        grid.setSizeFull();

        List<FB_DIM_ROUND> data = loadData();
        data.sort(Comparator.comparing(
                FB_DIM_ROUND::getRoundNo,
                Comparator.nullsLast(Integer::compareTo)
        ));

        grid.setItems(data);

        add(grid);
    }

    private List<FB_DIM_ROUND> loadData() {
        try {
            String json = QueryRESTDataClient.getRESTDataDocument(REST_URL);
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(json, new TypeReference<List<FB_DIM_ROUND>>() {});
        } catch (Exception e) {
            logger.severe("Eroare la încărcarea FB_DIM_ROUND: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}