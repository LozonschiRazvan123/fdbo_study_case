package org.datasource.jdbc.views.teams;

import org.datasource.jdbc.JDBCDataSourceConnector;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@Service
public class TeamsViewBuilder {

	private final String SQL_TEAMS_SELECT =
			"SELECT team_api_id, team_fifa_api_id, team_long_name, team_short_name " +
					"FROM public.teams";

	private List<TeamsView> teamsViewList = new ArrayList<>();

	private JDBCDataSourceConnector jdbcConnector;

	public TeamsViewBuilder(JDBCDataSourceConnector jdbcConnector) {
		this.jdbcConnector = jdbcConnector;
	}

	public List<TeamsView> getViewList() {
		return this.teamsViewList;
	}

	public TeamsViewBuilder build() {
		try (Connection jdbcConnection = jdbcConnector.getConnection()) {
			Statement selectStmt = jdbcConnection.createStatement();
			ResultSet rs = selectStmt.executeQuery(SQL_TEAMS_SELECT);

			teamsViewList = new ArrayList<>();
			while (rs.next()) {
				Integer teamApiId = rs.getInt("team_api_id");
				Integer teamFifaApiId = rs.getInt("team_fifa_api_id");
				String teamLongName = rs.getString("team_long_name");
				String teamShortName = rs.getString("team_short_name");

				teamsViewList.add(new TeamsView(
						teamApiId,
						teamFifaApiId,
						teamLongName,
						teamShortName
				));
			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return this;
	}
}