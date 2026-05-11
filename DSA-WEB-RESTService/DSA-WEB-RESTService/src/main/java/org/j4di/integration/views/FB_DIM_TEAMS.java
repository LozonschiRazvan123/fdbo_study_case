package org.j4di.integration.views;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

@Getter
@Entity
@Immutable
@Table(name = "fb_dim_teams")
public class FB_DIM_TEAMS {

    @Id
    private Long teamApiId;

    private Long teamFifaApiId;

    private String teamLongName;

    private String teamShortName;

    @Column(name = "team_name_norm")
    private String teamNameNorm;
}