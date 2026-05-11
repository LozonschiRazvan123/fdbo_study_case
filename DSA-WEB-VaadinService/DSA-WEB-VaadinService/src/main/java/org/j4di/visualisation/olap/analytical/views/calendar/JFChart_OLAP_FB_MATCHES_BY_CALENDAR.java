package org.j4di.visualisation.olap.analytical.views.calendar;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.j4di.visualisation.rest.QueryRESTDataClient;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import java.util.List;
import java.util.logging.Logger;

public class JFChart_OLAP_FB_MATCHES_BY_CALENDAR extends VerticalLayout {
    private static final Logger logger = Logger.getLogger(JFChart_OLAP_FB_MATCHES_BY_CALENDAR.class.getName());

    public JFChart_OLAP_FB_MATCHES_BY_CALENDAR() {
        loadChart();
    }

    private void loadChart() {
        try {
            String url = "http://localhost:8096/DSA-WEB-RESTService/rest/football/olap_calendar";
            String json = QueryRESTDataClient.getRESTDataDocument(url);

            ObjectMapper mapper = new ObjectMapper();
            List<OLAP_FB_MATCHES_BY_CALENDAR> rows = mapper.readValue(
                    json,
                    new TypeReference<List<OLAP_FB_MATCHES_BY_CALENDAR>>() {}
            );

            DefaultCategoryDataset dataset = new DefaultCategoryDataset();

            for (OLAP_FB_MATCHES_BY_CALENDAR row : rows) {
                String label = row.getYearVal() + "-" + row.getMonthVal();
                dataset.addValue(row.getTotalGoals(), "Goals", label);
            }

            JFreeChart chart = ChartFactory.createLineChart(
                    "Goals by Calendar",
                    "Period",
                    "Goals",
                    dataset
            );

            add(new Div(new com.vaadin.flow.component.Text("Chart created for OLAP calendar.")));
        } catch (Exception e) {
            logger.severe("Error loading OLAP calendar chart: " + e.getMessage());
            add(new Div(new com.vaadin.flow.component.Text("Error loading chart.")));
        }
    }
}