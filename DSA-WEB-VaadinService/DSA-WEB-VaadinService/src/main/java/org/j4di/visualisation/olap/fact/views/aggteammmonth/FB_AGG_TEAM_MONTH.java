package org.j4di.visualisation.olap.fact.views.aggteammmonth;

import java.io.Serializable;

public class FB_AGG_TEAM_MONTH implements Serializable {
    private String teamName;
    private Integer yearVal;
    private Integer monthVal;
    private Integer matchesPlayed;
    private Integer goalsFor;
    private Integer goalsAgainst;
    private Integer points;

    public FB_AGG_TEAM_MONTH() {
    }

    public FB_AGG_TEAM_MONTH(String teamName, Integer yearVal, Integer monthVal,
                             Integer matchesPlayed, Integer goalsFor,
                             Integer goalsAgainst, Integer points) {
        this.teamName = teamName;
        this.yearVal = yearVal;
        this.monthVal = monthVal;
        this.matchesPlayed = matchesPlayed;
        this.goalsFor = goalsFor;
        this.goalsAgainst = goalsAgainst;
        this.points = points;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public Integer getYearVal() {
        return yearVal;
    }

    public void setYearVal(Integer yearVal) {
        this.yearVal = yearVal;
    }

    public Integer getMonthVal() {
        return monthVal;
    }

    public void setMonthVal(Integer monthVal) {
        this.monthVal = monthVal;
    }

    public Integer getMatchesPlayed() {
        return matchesPlayed;
    }

    public void setMatchesPlayed(Integer matchesPlayed) {
        this.matchesPlayed = matchesPlayed;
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
}