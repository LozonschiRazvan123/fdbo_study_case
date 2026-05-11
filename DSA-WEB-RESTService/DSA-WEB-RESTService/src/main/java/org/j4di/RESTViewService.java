package org.j4di;

import org.j4di.analytical.views.FB_AGG_TEAM_MONTH;
import org.j4di.analytical.views.FB_AGG_TEAM_MONTH_Repository;
import org.j4di.access.views.football.PLAYERS_BASIC_VIEW;
import org.j4di.access.views.football.PLAYERS_REST_VIEW;
import org.j4di.access.views.football.PLAYERS_REST_VIEW_Repository;
import org.j4di.integration.views.*;
import org.j4di.integration.views.FB_DIM_CALENDAR;
import org.j4di.integration.views.FB_DIM_ROUND;
import org.j4di.integration.views.FB_DIM_TEAMS;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/football")
public class RESTViewService {

	private static final Logger logger = Logger.getLogger(RESTViewService.class.getName());

	@GetMapping(value = "/ping", produces = MediaType.TEXT_PLAIN_VALUE)
	@ResponseBody
	public String pingDataSource() {
		logger.info(">>>> RESTViewService is Up!");
		return "Ping response from football REST service!";
	}

	@Autowired
	private PLAYERS_REST_VIEW_Repository playersRestViewRepository;

	@Autowired
	private FB_DIM_TEAMS_Repository fbDimTeamsRepository;

	@Autowired
	private FB_DIM_CALENDAR_Repository fbDimCalendarRepository;

	@Autowired
	private FB_DIM_ROUND_Repository fbDimRoundRepository;

	@Autowired
	private FB_AGG_TEAM_MONTH_Repository fbAggTeamMonthRepository;

	@Autowired
	private FB_FACT_MATCHES_Repository fbFactMatchesRepository;

	@Autowired
	private FB_FACT_TEAM_MATCHES_Repository fbFactTeamMatchesRepository;

	@GetMapping(value = "/players", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	@ResponseBody
	public List<PLAYERS_REST_VIEW> getPlayers() {
		return playersRestViewRepository.getPlayers();
	}

	@GetMapping(value = "/players/basic", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	@ResponseBody
	public List<PLAYERS_REST_VIEW> getByPlayerName(@RequestParam String playerName) {
		return playersRestViewRepository.getByPlayerName(playerName);
	}

	@GetMapping(value = "/fb_dim_teams", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	@ResponseBody
	public List<FB_DIM_TEAMS> getFbDimTeams() {
		return fbDimTeamsRepository.get_FB_DIM_TEAMS();
	}

	@GetMapping(value = "/fb_dim_calendar", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	@ResponseBody
	public List<FB_DIM_CALENDAR> getFbDimCalendar() {
		return fbDimCalendarRepository.get_FB_DIM_CALENDAR();
	}

	@GetMapping(value = "/fb_dim_round", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	@ResponseBody
	public List<FB_DIM_ROUND> getFbDimRound() {
		return fbDimRoundRepository.get_FB_DIM_ROUND();
	}

	@GetMapping(value = "/fb_agg_team_month", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	@ResponseBody
	public List<FB_AGG_TEAM_MONTH> getFbAggTeamMonth() {
		return fbAggTeamMonthRepository.get_FB_AGG_TEAM_MONTH();
	}

	@GetMapping(value = "/fb_round_stats", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	@ResponseBody
	public List<FB_ROUND_STATS_VIEW> getFbRoundStats() {
		return fbDimRoundRepository.get_FB_ROUND_STATS();
	}

	@GetMapping(value = "/fb_fact_matches", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	@ResponseBody
	public List<FB_FACT_MATCHES> getFbFactMatches() {
		return fbFactMatchesRepository.get_FB_FACT_MATCHES();
	}

	@GetMapping(value = "/fb_fact_team_matches", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	@ResponseBody
	public List<FB_FACT_TEAM_MATCHES> getFbFactTeamMatches() {
		return fbFactTeamMatchesRepository.get_FB_FACT_TEAM_MATCHES();
	}
}
