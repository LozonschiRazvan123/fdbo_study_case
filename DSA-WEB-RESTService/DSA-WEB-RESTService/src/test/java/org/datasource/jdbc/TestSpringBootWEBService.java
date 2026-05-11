package org.datasource.jdbc;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.logging.Logger;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class TestSpringBootWEBService {
	private static Logger logger = Logger.getLogger(TestSpringBootWEBService.class.getName());

	private static String serviceURL = "http://localhost:8096/DSA-WEB-RESTService/rest/football";
	private RestTemplate restTemplate = new RestTemplate();

	@Test
	public void test1_REST_FB_DIM_TEAMS() {
		HttpHeaders headers = new HttpHeaders();
		headers.add(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE);
		headers.setBasicAuth("developer", "iis");

		String restDataEndpoint = serviceURL + "/fb_dim_teams";
		logger.info(">>> REST Data Endpoint: " + restDataEndpoint);

		ResponseEntity<String> responseEntity = this.restTemplate.exchange(
				restDataEndpoint,
				HttpMethod.GET,
				new HttpEntity<>(null, headers),
				String.class
		);

		logger.info("ResultSet JSON (test 1): " + responseEntity.getBody());
	}

	@Test
	public void test2_REST_FB_DIM_CALENDAR() {
		HttpHeaders headers = new HttpHeaders();
		headers.add(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE);
		headers.setBasicAuth("developer", "iis");

		String restDataEndpoint = serviceURL + "/fb_dim_calendar";
		logger.info(">>> REST Data Endpoint: " + restDataEndpoint);

		ResponseEntity<String> responseEntity = this.restTemplate.exchange(
				restDataEndpoint,
				HttpMethod.GET,
				new HttpEntity<>(null, headers),
				String.class
		);

		logger.info("ResultSet JSON (test 2): " + responseEntity.getBody());
	}

	@Test
	public void test3_REST_FB_DIM_ROUND() {
		HttpHeaders headers = new HttpHeaders();
		headers.add(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE);
		headers.setBasicAuth("developer", "iis");

		String restDataEndpoint = serviceURL + "/fb_dim_round";
		logger.info(">>> REST Data Endpoint: " + restDataEndpoint);

		ResponseEntity<String> responseEntity = this.restTemplate.exchange(
				restDataEndpoint,
				HttpMethod.GET,
				new HttpEntity<>(null, headers),
				String.class
		);

		logger.info("ResultSet JSON (test 3): " + responseEntity.getBody());
	}

	@Test
	public void test4_REST_PLAYERS() {
		HttpHeaders headers = new HttpHeaders();
		headers.add(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE);
		headers.setBasicAuth("developer", "iis");

		String restDataEndpoint = serviceURL + "/players";
		logger.info(">>> REST Data Endpoint: " + restDataEndpoint);

		ResponseEntity<String> responseEntity = this.restTemplate.exchange(
				restDataEndpoint,
				HttpMethod.GET,
				new HttpEntity<>(null, headers),
				String.class
		);

		logger.info("ResultSet JSON (test 4): " + responseEntity.getBody());
	}
}