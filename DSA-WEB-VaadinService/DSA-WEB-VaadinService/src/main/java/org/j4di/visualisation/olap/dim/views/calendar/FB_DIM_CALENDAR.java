package org.j4di.visualisation.olap.dim.views.calendar;

import java.io.Serializable;

public class FB_DIM_CALENDAR implements Serializable {
    private String dayVal;
    private Integer yearVal;
    private Integer monthVal;
    private String yearMonth;

    public FB_DIM_CALENDAR() {
    }

    public FB_DIM_CALENDAR(String dayVal, Integer yearVal, Integer monthVal, String yearMonth) {
        this.dayVal = dayVal;
        this.yearVal = yearVal;
        this.monthVal = monthVal;
        this.yearMonth = yearMonth;
    }

    public String getDayVal() {
        return dayVal;
    }

    public void setDayVal(String dayVal) {
        this.dayVal = dayVal;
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

    public String getYearMonth() {
        return yearMonth;
    }

    public void setYearMonth(String yearMonth) {
        this.yearMonth = yearMonth;
    }
}
