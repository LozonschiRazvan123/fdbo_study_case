package org.j4di.visualisation.olap.analytical.views.round_result;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.j4di.visualisation.MainView;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;
import org.vaadin.addon.JFreeChartWrapper;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@PageTitle("JFChart_FB_ROUND_STATS")
@Route(value = "JFChart_FB_ROUND_STATS", layout = MainView.class)
public class JFChart_OLAP_FB_ROUND_RESULT extends VerticalLayout {

    private static final Logger logger = Logger.getLogger(JFChart_OLAP_FB_ROUND_RESULT.class.getName());

    private final String restDataServiceURL =
            "http://localhost:8096/DSA-WEB-RESTService/rest/football/fb_round_stats";

    private List<OLAP_FB_ROUND_RESULT> dataList = new ArrayList<>();
    private final DefaultCategoryDataset dataSet = new DefaultCategoryDataset();

    private final Grid<OLAP_FB_ROUND_RESULT> dataGrid = new Grid<>(OLAP_FB_ROUND_RESULT.class, false);
    private JFreeChart chart;
    private JFreeChartWrapper chartWrapper;

    public JFChart_OLAP_FB_ROUND_RESULT() {
        initDataSet();
        initDataGridChart();

        chartWrapper = new JFreeChartWrapper(chart);
        chartWrapper.setHeight("500px");
        chartWrapper.setWidth("700px");

        dataGrid.setHeight("400px");
        dataGrid.setWidth("700px");

        add(new HorizontalLayout(
                chartWrapper,
                new VerticalLayout(new H3("Chart Data"), dataGrid)
        ));
    }

    private void initDataSet() {
        this.dataList = this.getRESTData();

        for (OLAP_FB_ROUND_RESULT data : dataList) {
            this.dataSet.addValue(
                    data.totalGoals(),
                    "Total Goals",
                    data.round() + " / " + data.result()
            );
        }
    }

    private void initDataGridChart() {
        dataGrid.addColumn(OLAP_FB_ROUND_RESULT::round).setHeader("round");
        dataGrid.addColumn(OLAP_FB_ROUND_RESULT::result).setHeader("result");
        dataGrid.addColumn(OLAP_FB_ROUND_RESULT::noMatches).setHeader("noMatches");
        dataGrid.addColumn(OLAP_FB_ROUND_RESULT::totalGoals).setHeader("totalGoals");

        dataGrid.setItems(dataList);

        chart = ChartFactory.createBarChart(
                "Round Statistics",
                "Round / Result",
                "Total Goals",
                this.dataSet,
                PlotOrientation.VERTICAL,
                false,
                true,
                false
        );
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