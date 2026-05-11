package org.j4di.visualisation.olap.analytical.views.team_month;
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

@PageTitle("SOChart_FB_AGG_TEAM_MONTH")
@Route(value = "SOChart_FB_AGG_TEAM_MONTH", layout = MainView.class)
public class SOChart_FB_AGG_TEAM_MONTH extends VerticalLayout {

    private static final Logger logger = Logger.getLogger(SOChart_FB_AGG_TEAM_MONTH.class.getName());

    private final String restDataServiceURL =
            "http://localhost:8096/DSA-WEB-RESTService/rest/football/fb_agg_team_month";

    private List<FB_AGG_TEAM_MONTH> dataList = new ArrayList<>();
    private final Data dataSet = new Data();
    private final CategoryData categoryDataSet = new CategoryData();

    private final Grid<FB_AGG_TEAM_MONTH> dataGrid = new Grid<>(FB_AGG_TEAM_MONTH.class, false);
    private final SOChart soChart = new SOChart();

    /*public SOChart_FB_AGG_TEAM_MONTH() {
        initDataSet();
        initDataGridChart();

        dataGrid.setHeight("400px");
        dataGrid.setWidth("700px");

        add(new HorizontalLayout(
                soChart,
                new VerticalLayout(new H3("Chart Data"), dataGrid)
        ));
    }*/

    public SOChart_FB_AGG_TEAM_MONTH() {
        initDataSet();
        initDataGridChart();

        soChart.setWidth("1000px");
        soChart.setHeight("600px");

        dataGrid.setHeight("500px");
        dataGrid.setWidth("700px");

        HorizontalLayout layout = new HorizontalLayout(
                soChart,
                new VerticalLayout(new H3("Chart Data"), dataGrid)
        );
        layout.setWidthFull();

        add(layout);
    }

    private void initDataSet() {
        this.dataList = this.getRESTData();

        for (FB_AGG_TEAM_MONTH data : dataList) {
            this.categoryDataSet.add(data.teamName() + " " + data.yearVal() + "-" + data.monthVal());
            this.dataSet.add(data.points());
        }

        logger.info("DEBUG: dataSet initialized");
    }

    private void initDataGridChart() {
        dataGrid.addColumn(FB_AGG_TEAM_MONTH::teamName).setHeader("teamName");
        dataGrid.addColumn(FB_AGG_TEAM_MONTH::yearVal).setHeader("yearVal");
        dataGrid.addColumn(FB_AGG_TEAM_MONTH::monthVal).setHeader("monthVal");
        dataGrid.addColumn(FB_AGG_TEAM_MONTH::matchesPlayed).setHeader("matchesPlayed");
        dataGrid.addColumn(FB_AGG_TEAM_MONTH::goalsFor).setHeader("goalsFor");
        dataGrid.addColumn(FB_AGG_TEAM_MONTH::goalsAgainst).setHeader("goalsAgainst");
        dataGrid.addColumn(FB_AGG_TEAM_MONTH::points).setHeader("points");

        dataGrid.setItems(dataList);

        LineChart lineChart = new LineChart(categoryDataSet, dataSet);
        lineChart.setName("SOChart_FB_AGG_TEAM_MONTH");

        RectangularCoordinate rc = new RectangularCoordinate(
                new XAxis(categoryDataSet),
                new YAxis(dataSet)
        );

        lineChart.plotOn(rc);
        soChart.add(rc, lineChart);
    }

    private List<FB_AGG_TEAM_MONTH> getRESTData() {
        try {
            RestTemplate restTemplate = new RestTemplate();

            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE);

            ResponseEntity<List<FB_AGG_TEAM_MONTH>> responseEntity = restTemplate.exchange(
                    restDataServiceURL,
                    HttpMethod.GET,
                    new HttpEntity<>(null, headers),
                    new ParameterizedTypeReference<List<FB_AGG_TEAM_MONTH>>() {}
            );

            List<FB_AGG_TEAM_MONTH> body = responseEntity.getBody();
            logger.info("DEBUG getRESTData: responseEntity size = " + (body == null ? 0 : body.size()));

            return body != null ? body : new ArrayList<>();
        } catch (Exception ex) {
            logger.severe("Eroare la getRESTData: " + ex.getMessage());
            ex.printStackTrace();
            return new ArrayList<>();
        }
    }
}