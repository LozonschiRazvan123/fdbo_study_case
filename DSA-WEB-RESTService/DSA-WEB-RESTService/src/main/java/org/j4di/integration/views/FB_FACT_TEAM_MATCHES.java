package org.j4di.integration.views;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table(name = "fb_fact_team_matches")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FB_FACT_TEAM_MATCHES {

    @Id
    @Column(name = "match_date")
    @Temporal(TemporalType.DATE)
    private Date matchDate;

    @Column(name = "round")
    private String round;

    @Column(name = "team_name")
    private String teamName;

    @Column(name = "opponent")
    private String opponent;

    @Column(name = "venue")
    private String venue;

    @Column(name = "goals_for")
    private Integer goalsFor;

    @Column(name = "goals_against")
    private Integer goalsAgainst;

    @Column(name = "points")
    private Integer points;

    @Column(name = "team_result")
    private String teamResult;

    @Column(name = "match_state")
    private String matchState;
}
