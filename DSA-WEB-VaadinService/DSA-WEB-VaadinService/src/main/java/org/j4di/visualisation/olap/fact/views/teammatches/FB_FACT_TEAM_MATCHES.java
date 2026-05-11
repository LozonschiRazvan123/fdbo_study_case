package org.j4di.visualisation.olap.fact.views.teammatches;

import java.io.Serializable;

public class FB_FACT_TEAM_MATCHES implements Serializable {
    private String matchDate;
    private String round;
    private String teamName;
    private String opponent;
    private String venue;
    private Integer goalsFor;
    private Integer goalsAgainst;
    private Integer points;
    private String teamResult;
    private String matchState;

    public FB_FACT_TEAM_MATCHES() {
    }

    public FB_FACT_TEAM_MATCHES(String matchDate, String round, String teamName,
                                String opponent, String venue, Integer goalsFor,
                                Integer goalsAgainst, Integer points,
                                String teamResult, String matchState) {
        this.matchDate = matchDate;
        this.round = round;
        this.teamName = teamName;
        this.opponent = opponent;
        this.venue = venue;
        this.goalsFor = goalsFor;
        this.goalsAgainst = goalsAgainst;
        this.points = points;
        this.teamResult = teamResult;
        this.matchState = matchState;
    }

    public String getMatchDate() {
        return matchDate;
    }

    public void setMatchDate(String matchDate) {
        this.matchDate = matchDate;
    }

    public String getRound() {
        return round;
    }

    public void setRound(String round) {
        this.round = round;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getOpponent() {
        return opponent;
    }

    public void setOpponent(String opponent) {
        this.opponent = opponent;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public Integer getGoalsFor() {
        return goalsFor;
    }

    public void setGoalsFor(Integer goalsFor) {
        this.goalsFor = goalsFor;
    }

    public Integer getGoalsAgainst() {
        return goalsAgainst;
    }

    public void setGoalsAgainst(Integer goalsAgainst) {
        this.goalsAgainst = goalsAgainst;
    }

    public Integer getPoints() {
        return points;
    }

    public void setPoints(Integer points) {
        this.points = points;
    }

    public String getTeamResult() {
        return teamResult;
    }

    public void setTeamResult(String teamResult) {
        this.teamResult = teamResult;
    }

    public String getMatchState() {
        return matchState;
    }

    public void setMatchState(String matchState) {
        this.matchState = matchState;
    }
}