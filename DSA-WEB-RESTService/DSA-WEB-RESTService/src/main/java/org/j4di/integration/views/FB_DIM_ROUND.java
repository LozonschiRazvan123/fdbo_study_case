package org.j4di.integration.views;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "fb_dim_round")
public class FB_DIM_ROUND {

    @Id
    @Column(name = "round")
    private String round;

    @Column(name = "round_no")
    private Integer roundNo;

    public FB_DIM_ROUND() {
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