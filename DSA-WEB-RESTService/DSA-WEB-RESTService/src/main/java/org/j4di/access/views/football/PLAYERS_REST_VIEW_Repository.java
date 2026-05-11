package org.j4di.access.views.football;

import org.j4di.access.views.football.PLAYERS_REST_VIEW;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PLAYERS_REST_VIEW_Repository extends JpaRepository<PLAYERS_REST_VIEW, Long> {

    @Query("SELECT p FROM PLAYERS_REST_VIEW p")
    List<PLAYERS_REST_VIEW> getPlayers();

    @Query("SELECT p FROM PLAYERS_REST_VIEW p WHERE p.playerName = :playerName")
    List<PLAYERS_REST_VIEW> getByPlayerName(String playerName);
}
