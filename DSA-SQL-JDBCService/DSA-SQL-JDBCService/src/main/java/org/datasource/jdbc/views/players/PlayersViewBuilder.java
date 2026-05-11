package org.datasource.jdbc.views.players;

import org.datasource.jdbc.JDBCDataSourceConnector;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@Service
public class PlayersViewBuilder {

    private List<PlayersView> viewList = new ArrayList<>();
    private final JDBCDataSourceConnector dataSourceConnector;

    public PlayersViewBuilder(JDBCDataSourceConnector dataSourceConnector) {
        this.dataSourceConnector = dataSourceConnector;
    }

    public List<PlayersView> getViewList() {
        return viewList;
    }

    public PlayersViewBuilder build() throws Exception {
        viewList = new ArrayList<>();

        Connection connection = dataSourceConnector.getConnection();
        Statement stmt = connection.createStatement();

        String sql = """
                SELECT player_api_id,
                       player_fifa_api_id,
                       player_name,
                       birthday,
                       height,
                       weight
                FROM public.players
                """;

        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            viewList.add(new PlayersView(
                    rs.getLong("player_api_id"),
                    rs.getLong("player_fifa_api_id"),
                    rs.getString("player_name"),
                    rs.getString("birthday"),
                    rs.getDouble("height"),
                    rs.getDouble("weight")
            ));
        }

        rs.close();
        stmt.close();
        return this;
    }
}