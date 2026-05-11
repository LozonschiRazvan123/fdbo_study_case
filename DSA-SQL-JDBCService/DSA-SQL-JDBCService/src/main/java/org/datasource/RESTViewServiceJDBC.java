package org.datasource;

import org.datasource.jdbc.JDBCDataSourceConnector;
import org.datasource.jdbc.views.players.PlayersView;
import org.datasource.jdbc.views.players.PlayersViewBuilder;
import org.datasource.jdbc.views.teams.TeamsView;
import org.datasource.jdbc.views.teams.TeamsViewBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/football")
public class RESTViewServiceJDBC {

	private static Logger logger = Logger.getLogger(RESTViewServiceJDBC.class.getName());

	@RequestMapping(value = "/ping", method = RequestMethod.GET,
			produces = {MediaType.TEXT_PLAIN_VALUE})
	@ResponseBody
	public String ping() {
		logger.info(">>>> DSA-SQL-JDBCService:: RESTViewService is Up!");
		return "Ping response from DSA-SQL-JDBCService!";
	}

	@RequestMapping(value = "/TeamsView", method = RequestMethod.GET,
			produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	@ResponseBody
	public List<TeamsView> get_TeamsView() {
		return teamsViewBuilder.build().getViewList();
	}

	@RequestMapping(value = "/PlayersView", method = RequestMethod.GET,
			produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	@ResponseBody
	public List<PlayersView> get_PlayersView() throws Exception{
		return playersViewBuilder.build().getViewList();
	}

	@Autowired
	private JDBCDataSourceConnector jdbcConnector;

	@Autowired
	private TeamsViewBuilder teamsViewBuilder;

	@Autowired
	private PlayersViewBuilder playersViewBuilder;
}