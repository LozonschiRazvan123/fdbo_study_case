package org.datasource;

import org.datasource.csv.teamaliases.TeamAliasCSVViewBuilder;
import org.datasource.csv.teamaliases.TeamAliasView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;

@RestController
public class RESTViewServiceCSV {

	private static final Logger logger =
			Logger.getLogger(RESTViewServiceCSV.class.getName());

	@Autowired
	private TeamAliasCSVViewBuilder teamAliasCSVViewBuilder;

	@RequestMapping(
			value = "/TeamAliasView",
			method = RequestMethod.GET,
			produces = {
					MediaType.APPLICATION_JSON_VALUE,
					MediaType.APPLICATION_XML_VALUE
			}
	)
	@ResponseBody
	public List<TeamAliasView> get_TeamAliasView() throws Exception {

		List<TeamAliasView> viewList;

		if (teamAliasCSVViewBuilder.getViewList().isEmpty()) {
			viewList = teamAliasCSVViewBuilder.build().getViewList();
		} else {
			viewList = teamAliasCSVViewBuilder.getViewList();
		}

		return viewList;
	}
}