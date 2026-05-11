package org.j4di.visualisation.datasources.locations;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.j4di.visualisation.MainView;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@PageTitle("DataGrid_DEPARTAMENTS_CITIES_VIEW_ALL")
@Route(value = "DataGrid_DEPARTAMENTS_CITIES_VIEW_ALL", layout = MainView.class)
public class DataGrid_DEPARTAMENTS_CITIES_VIEW_ALL extends VerticalLayout {
    private static Logger logger = Logger.getLogger(DataGrid_DEPARTAMENTS_CITIES_VIEW_ALL.class.getName());
    // Data Model
    private final String restDataServiceURL = "http://localhost:9990/DSA-SparkSQL-Service/rest/view/DEPARTAMENTS_CITIES_VIEW_ALL";
    private List<DEPARTAMENTS_CITIES_VIEW_ALL> dataList = new ArrayList<>();
    // Visualization View Model
    private Grid<DEPARTAMENTS_CITIES_VIEW_ALL> dataGrid = new Grid<>(DEPARTAMENTS_CITIES_VIEW_ALL.class);
    //
    public DataGrid_DEPARTAMENTS_CITIES_VIEW_ALL() {
        initDataSet();
        initDataGrid();
        //
        //dataGrid.setHeight("400px");
        //dataGrid.setWidth("600px");
        add(new VerticalLayout(new H3("Data Source: PRODUCTS_VIEW"), dataGrid));
    }

    //
    private void initDataSet() {
        // REST Data Model
        this.dataList = getRESTData();
    }
    private void initDataGrid(){
        dataGrid.setItems(dataList);
    }
    // https://www.baeldung.com/spring-parameterized-type-reference
    private List<DEPARTAMENTS_CITIES_VIEW_ALL> getRESTData(){
        RestTemplate restTemplate = new RestTemplate();
        //
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE);
        // Manage credentials
        headers.setBasicAuth("spark", "sql");
        //
        List<DEPARTAMENTS_CITIES_VIEW_ALL> responseEntity = restTemplate.exchange(
                this.restDataServiceURL,
                HttpMethod.GET,
                new HttpEntity<>(headers),
                new ParameterizedTypeReference<List<DEPARTAMENTS_CITIES_VIEW_ALL>>() {}
                //SQLResponse.class
        ).getBody();
        //
        logger.info("DEBUG getRESTData: responseEntity: " + responseEntity);
        //
        return responseEntity;
    }
}