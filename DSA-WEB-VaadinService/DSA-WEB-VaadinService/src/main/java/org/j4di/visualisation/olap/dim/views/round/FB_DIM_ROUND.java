package org.j4di.visualisation.olap.dim.views.round;

import java.io.Serializable;

public class FB_DIM_ROUND implements Serializable {
    private String round;
    private Integer roundNo;

    public FB_DIM_ROUND() {
    }

    public FB_DIM_ROUND(String round, Integer roundNo) {
        this.round = round;
        this.roundNo = roundNo;
    }

    public String getRound() {
        return round;
    }

    public void setRound(String round) {
        this.round = round;
    }

    public Integer getRoundNo() {
        return roundNo;
    }

    public void setRoundNo(Integer roundNo) {
        this.roundNo = roundNo;
    }
}