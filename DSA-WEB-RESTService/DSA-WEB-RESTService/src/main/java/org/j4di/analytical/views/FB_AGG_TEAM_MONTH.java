package org.j4di.analytical.views;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

@Getter
@Entity
@Immutable
@IdClass(FB_AGG_TEAM_MONTH_ID.class)
@Table(name = "fb_agg_team_month")
public class FB_AGG_TEAM_MONTH {

    @Id
    @Column(name = "team_name")
    private String teamName;

    @Id
    @Column(name = "year_val")
    private Integer yearVal;

    @Id
    @Column(name = "month_val")
    private Integer monthVal;

    @Column(name = "matches_played")
    private Long matchesPlayed;

    @Column(name = "goals_for")
    private Long goalsFor;

    @Column(name = "goals_against")
    private Long goalsAgainst;

    @Column(name = "points")
    private Long points;
}