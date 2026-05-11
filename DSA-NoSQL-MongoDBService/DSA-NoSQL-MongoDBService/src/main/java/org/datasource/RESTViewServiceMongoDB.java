package org.datasource;

import org.datasource.mongodb.views.departamentscities.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.logging.Logger;


/*	REST Service URL
	http://localhost:8093/DSA-NoSQL-MongoDBService/rest/locations/DepartamentView
	http://localhost:8093/DSA-NoSQL-MongoDBService/rest/locations/CityView
	http://localhost:8093/DSA-NoSQL-MongoDBService/rest/locations/DepartamentsListView
*/
@RestController
@RequestMapping("/football")
public class RESTViewServiceMongoDB {

	private static Logger logger = Logger.getLogger(RESTViewServiceMongoDB.class.getName());

	@RequestMapping(value = "/ping", method = RequestMethod.GET,
			produces = {MediaType.TEXT_PLAIN_VALUE})
	@ResponseBody
	public String pingDataSource() {
		logger.info(">>>> RESTViewServiceMongoDB is Up!");
		return "Ping response from RESTViewServiceMongoDB!";
	}

	@RequestMapping(value = "/MatchesView", method = RequestMethod.GET,
			produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	@ResponseBody
	public List<org.datasource.mongodb.views.departamentscities.MatchView> get_MatchesView() throws Exception {
		return this.viewBuilder.build().getViewList();
	}

	@Autowired
	private MatchViewBuilder viewBuilder;
}