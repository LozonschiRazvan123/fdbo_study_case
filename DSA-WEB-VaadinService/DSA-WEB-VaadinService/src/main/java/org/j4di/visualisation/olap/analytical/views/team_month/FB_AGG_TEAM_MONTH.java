package org.j4di.visualisation.olap.analytical.views.team_month;


public record FB_AGG_TEAM_MONTH(
        Integer monthVal,
        String teamName,
        Integer yearVal,
        Integer goalsAgainst,
        Integer goalsFor,
        Integer matchesPlayed,
        Integer points
) {}