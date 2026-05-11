package org.j4di.analytical.views;

import java.io.Serializable;
import java.util.Objects;

public class FB_AGG_TEAM_MONTH_ID implements Serializable {

    private String teamName;
    private Integer yearVal;
    private Integer monthVal;

    public FB_AGG_TEAM_MONTH_ID() {
    }

    public FB_AGG_TEAM_MONTH_ID(String teamName, Integer yearVal, Integer monthVal) {
        this.teamName = teamName;
        this.yearVal = yearVal;
        this.monthVal = monthVal;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FB_AGG_TEAM_MONTH_ID that)) return false;
        return Objects.equals(teamName, that.teamName)
                && Objects.equals(yearVal, that.yearVal)
                && Objects.equals(monthVal, that.monthVal);
    }

    @Override
    public int hashCode() {
        return Objects.hash(teamName, yearVal, monthVal);
    }
}