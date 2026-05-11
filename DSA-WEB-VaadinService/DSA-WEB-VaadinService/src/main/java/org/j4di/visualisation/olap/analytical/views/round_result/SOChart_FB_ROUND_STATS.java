package org.j4di.visualisation.olap.analytical.views.round_result;

import com.storedobject.chart.*;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.j4di.visualisation.MainView;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@PageTitle("SOChart_FB_ROUND_STATS")
@Route(value = "SOChart_FB_ROUND_STATS", layout = MainView.class)
public class SOChart_FB_ROUND_STATS extends VerticalLayout {

    private static final Logger logger = Logger.getLogger(SOChart_FB_ROUND_STATS.class.getName());

    private final String restDataServiceURL =
            "http://localhost:8096/DSA-WEB-RESTService/rest/football/fb_round_stats";

    private List<OLAP_FB_ROUND_RESULT> dataList = new ArrayList<>();
    private final Data dataSet = new Data();
    private final CategoryData categoryDataSet = new CategoryData();

    private final Grid<OLAP_FB_ROUND_RESULT> dataGrid = new Grid<>(OLAP_FB_ROUND_RESULT.class, false);
    private final SOChart soChart = new SOChart();

    public SOChart_FB_ROUND_STATS() {
        setSizeFull();

        initDataSet();
        initDataGridChart();

        soChart.setWidth("1200px");
        soChart.setHeight("750px");

        dataGrid.setHeight("750px");
        dataGrid.setWidth("500px");

        VerticalLayout gridWrapper = new VerticalLayout(new H3("Chart Data"), dataGrid);
        gridWrapper.setPadding(false);
        gridWrapper.setSpacing(true);
        gridWrapper.setWidth("520px");

        HorizontalLayout layout = new HorizontalLayout(soChart, gridWrapper);
        layout.setSizeFull();
        layout.setSpacing(true);
        layout.expand(soChart);

        add(layout);
        expand(layout);
    }

    private void initDataSet() {
        this.dataList = this.getRESTData();

        for (OLAP_FB_ROUND_RESULT data : dataList) {
            String resultLabel = data.result() == null ? "TOTAL" : data.result();
            this.categoryDataSet.add(data.round() + " / " + resultLabel);
            this.dataSet.add(data.totalGoals());
        }
    }

    private void initDataGridChart() {
        dataGrid.addColumn(OLAP_FB_ROUND_RESULT::round).setHeader("round");
        dataGrid.addColumn(data -> data.result() == null ? "TOTAL" : data.result()).setHeader("result");
        dataGrid.addColumn(OLAP_FB_ROUND_RESULT::noMatches).setHeader("noMatches");
        dataGrid.addColumn(OLAP_FB_ROUND_RESULT::totalGoals).setHeader("totalGoals");

        dataGrid.setItems(dataList);

        BarChart chart = new BarChart(categoryDataSet, dataSet);
        chart.setName("SOChart_FB_ROUND_STATS");

        RectangularCoordinate rc = new RectangularCoordinate(
                new XAxis(categoryDataSet),
                new YAxis(dataSet)
        );

        chart.plotOn(rc);
        soChart.add(rc, chart);
    }

    private List<OLAP_FB_ROUND_RESULT> getRESTData() {
        try {
            RestTemplate restTemplate = new RestTemplate();

            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE);

            ResponseEntity<List<OLAP_FB_ROUND_RESULT>> responseEntity = restTemplate.exchange(
                    restDataServiceURL,
                    HttpMethod.GET,
                    new HttpEntity<>(null, headers),
                    new ParameterizedTypeReference<List<OLAP_FB_ROUND_RESULT>>() {}
            );

            List<OLAP_FB_ROUND_RESULT> body = responseEntity.getBody();
            return body != null ? body : new ArrayList<>();
        } catch (Exception ex) {
            logger.severe("Eroare la getRESTData: " + ex.getMessage());
            ex.printStackTrace();
            return new ArrayList<>();
        }
    }
}