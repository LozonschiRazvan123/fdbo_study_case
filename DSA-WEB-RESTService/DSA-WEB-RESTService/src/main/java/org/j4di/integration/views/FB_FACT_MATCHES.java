package org.j4di.integration.views;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table(name = "fb_fact_matches")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FB_FACT_MATCHES {

    @Id
    @Column(name = "match_date")
    @Temporal(TemporalType.DATE)
    private Date matchDate;

    @Column(name = "round")
    private String round;

    @Column(name = "match_time")
    private String matchTime;

    @Column(name = "home_team")
    private String homeTeam;

    @Column(name = "away_team")
    private String awayTeam;

    @Column(name = "ht_home")
    private Integer htHome;

    @Column(name = "ht_away")
    private Integer htAway;

    @Column(name = "ft_home")
    private Integer ftHome;

    @Column(name = "ft_away")
    private Integer ftAway;

    @Column(name = "total_goals")
    private Integer totalGoals;

    @Column(name = "result")
    private String result;

    @Column(name = "match_state")
    private String matchState;
}
