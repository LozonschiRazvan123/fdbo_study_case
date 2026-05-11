package org.j4di.visualisation.datasources.products;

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

@PageTitle("DataGrid_PRODUCTS_VIEW")
@Route(value = "DataGrid_PRODUCTS_VIEW", layout = MainView.class)
public class DataGrid_PRODUCTS_VIEW extends VerticalLayout {
    private static Logger logger = Logger.getLogger(DataGrid_PRODUCTS_VIEW.class.getName());
    // Data Model
    private final String restDataServiceURL = "http://localhost:9990/DSA-SparkSQL-Service/rest/view/PRODUCTS_VIEW";
    private List<PRODUCTS_VIEW> dataList = new ArrayList<>();
    // Visualization View Model
    private Grid<PRODUCTS_VIEW> dataGrid = new Grid<>(PRODUCTS_VIEW.class);
    //
    public DataGrid_PRODUCTS_VIEW() {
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
        dataGrid.setColumns("productCode", "prodName", "prodCategory", "basePrice");
    }
    // https://www.baeldung.com/spring-parameterized-type-reference
    private List<PRODUCTS_VIEW> getRESTData(){
        RestTemplate restTemplate = new RestTemplate();
        //
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE);
        // Manage credentials
        headers.setBasicAuth("spark", "sql");
        //
        List<PRODUCTS_VIEW> responseEntity = restTemplate.exchange(
                this.restDataServiceURL,
                HttpMethod.GET,
                new HttpEntity<>(headers),
                new ParameterizedTypeReference<List<PRODUCTS_VIEW>>() {}
                //SQLResponse.class
        ).getBody();
        //
        logger.info("DEBUG getRESTData: responseEntity: " + responseEntity);
        //
        return responseEntity;
    }
}