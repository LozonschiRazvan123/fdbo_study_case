package org.j4di.visualisation.olap.dim.views.teams;

import java.io.Serializable;

public class FB_DIM_TEAMS implements Serializable {
    private Long teamApiId;
    private Long teamFifaApiId;
    private String teamLongName;
    private String teamShortName;
    private String teamNameNorm;

    public FB_DIM_TEAMS() {
    }

    public FB_DIM_TEAMS(Long teamApiId,
                        Long teamFifaApiId,
                        String teamLongName,
                        String teamShortName,
                        String teamNameNorm) {
        this.teamApiId = teamApiId;
        this.teamFifaApiId = teamFifaApiId;
        this.teamLongName = teamLongName;
        this.teamShortName = teamShortName;
        this.teamNameNorm = teamNameNorm;
    }

    public Long getTeamApiId() {
        return teamApiId;
    }

    public void setTeamApiId(Long teamApiId) {
        this.teamApiId = teamApiId;
    }

    public Long getTeamFifaApiId() {
        return teamFifaApiId;
    }

    public void setTeamFifaApiId(Long teamFifaApiId) {
        this.teamFifaApiId = teamFifaApiId;
    }

    public String getTeamLongName() {
        return teamLongName;
    }

    public void setTeamLongName(String teamLongName) {
        this.teamLongName = teamLongName;
    }

    public String getTeamShortName() {
        return teamShortName;
    }

    public void setTeamShortName(String teamShortName) {
        this.teamShortName = teamShortName;
    }

    public String getTeamNameNorm() {
        return teamNameNorm;
    }

    public void setTeamNameNorm(String teamNameNorm) {
        this.teamNameNorm = teamNameNorm;
    }
}