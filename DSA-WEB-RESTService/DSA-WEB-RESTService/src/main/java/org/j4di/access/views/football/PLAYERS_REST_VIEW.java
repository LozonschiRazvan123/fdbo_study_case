package org.j4di.access.views.football;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

@Getter
@Entity
@Immutable
@Table(name = "players_rest_view")
public class PLAYERS_REST_VIEW {

    @Id
    private Long playerApiId;

    private Long playerFifaApiId;
    private String playerName;
    private String birthday;
    private Double height;
    private Double weight;
}