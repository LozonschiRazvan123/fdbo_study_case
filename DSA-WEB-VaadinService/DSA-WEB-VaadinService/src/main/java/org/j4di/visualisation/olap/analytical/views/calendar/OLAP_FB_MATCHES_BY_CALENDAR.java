package org.j4di.visualisation.olap.analytical.views.calendar;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OLAP_FB_MATCHES_BY_CALENDAR {
    private Integer yearVal;
    private Integer monthVal;
    private Date dayVal;
    private Long noMatches;
    private Long totalGoals;
}