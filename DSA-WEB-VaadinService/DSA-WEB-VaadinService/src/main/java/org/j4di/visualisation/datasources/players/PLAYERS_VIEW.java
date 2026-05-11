package org.j4di.visualisation.datasources.players;

public record PLAYERS_VIEW(
        Long playerApiId,
        Long playerFifaApiId,
        String playerName,
        String birthday,
        Double height,
        Double weight
) {
}