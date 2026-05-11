package org.j4di.visualisation.olap.fact.views.matches;

import java.io.Serializable;

public class FB_FACT_MATCHES implements Serializable {
    private String round;
    private String matchDate;
    private String matchTime;
    private String homeTeam;
    private String awayTeam;
    private Integer htHome;
    private Integer htAway;
    private Integer ftHome;
    private Integer ftAway;
    private Integer totalGoals;
    private String result;
    private String matchState;

    public FB_FACT_MATCHES() {
    }

    public FB_FACT_MATCHES(String round, String matchDate, String matchTime,
                           String homeTeam, String awayTeam,
                           Integer htHome, Integer htAway,
                           Integer ftHome, Integer ftAway,
                           Integer totalGoals, String result, String matchState) {
        this.round = round;
        this.matchDate = matchDate;
        this.matchTime = matchTime;
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.htHome = htHome;
        this.htAway = htAway;
        this.ftHome = ftHome;
        this.ftAway = ftAway;
        this.totalGoals = totalGoals;
        this.result = result;
        this.matchState = matchState;
    }

    public String getRound() {
        return round;
    }

    public void setRound(String round) {
        this.round = round;
    }

    public String getMatchDate() {
        return matchDate;
    }

    public void setMatchDate(String matchDate) {
        this.matchDate = matchDate;
    }

    public String getMatchTime() {
        return matchTime;
    }

    public void setMatchTime(String matchTime) {
        this.matchTime = matchTime;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public void setHomeTeam(String homeTeam) {
        this.homeTeam = homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public void setAwayTeam(String awayTeam) {
        this.awayTeam = awayTeam;
    }

    public Integer getHtHome() {
        return htHome;
    }

    public void setHtHome(Integer htHome) {
        this.htHome = htHome;
    }

    public Integer getHtAway() {
        return htAway;
    }

    public void setHtAway(Integer htAway) {
        this.htAway = htAway;
    }

    public Integer getFtHome() {
        return ftHome;
    }

    public void setFtHome(Integer ftHome) {
        this.ftHome = ftHome;
    }

    public Integer getFtAway() {
        return ftAway;
    }

    public void setFtAway(Integer ftAway) {
        this.ftAway = ftAway;
    }

    public Integer getTotalGoals() {
        return totalGoals;
    }

    public void setTotalGoals(Integer totalGoals) {
        this.totalGoals = totalGoals;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getMatchState() {
        return matchState;
    }

    public void setMatchState(String matchState) {
        this.matchState = matchState;
    }
}
