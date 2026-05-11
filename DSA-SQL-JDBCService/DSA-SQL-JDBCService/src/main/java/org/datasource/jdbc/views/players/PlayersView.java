package org.datasource.jdbc.views.players;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor(force = true)
public class PlayersView {
    private Long playerApiId;
    private Long playerFifaApiId;
    private String playerName;
    private String birthday;
    private Double height;
    private Double weight;
}