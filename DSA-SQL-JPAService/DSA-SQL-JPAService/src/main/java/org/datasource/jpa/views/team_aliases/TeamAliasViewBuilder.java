package org.datasource.jpa.views.team_aliases;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.datasource.jpa.JPADataSourceConnector;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@Service
public class TeamAliasViewBuilder {
    private static Logger logger = Logger.getLogger(TeamAliasViewBuilder.class.getName());

    protected String JPQL_TEAM_ALIAS_SELECT =
            "SELECT NEW org.datasource.jpa.views.team_aliases.TeamAliasView(" +
                    "t.sourceName, t.canonicalName" +
                    ") FROM TeamAliasView t";

    protected List<TeamAliasView> teamAliasList = new ArrayList<>();

    protected JPADataSourceConnector dataSourceConnector;

    public TeamAliasViewBuilder(JPADataSourceConnector dataSourceConnector) {
        this.dataSourceConnector = dataSourceConnector;
    }

    public List<TeamAliasView> getTeamAliasList() {
        return teamAliasList;
    }

    public TeamAliasViewBuilder build() {
        return this.select();
    }

    protected TeamAliasViewBuilder select() {
        EntityManager em = dataSourceConnector.getEntityManager();
        Query viewQuery = em.createQuery(JPQL_TEAM_ALIAS_SELECT);
        this.teamAliasList = viewQuery.getResultList();
        return this;
    }
}