package org.j4di.visualisation.datasources.teams;

public record TEAMS_VIEW(
        Long teamApiId,
        Long teamFifaApiId,
        String teamLongName,
        String teamShortName
) {
}
