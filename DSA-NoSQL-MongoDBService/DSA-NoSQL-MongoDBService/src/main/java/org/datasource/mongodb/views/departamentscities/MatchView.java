package org.datasource.mongodb.views.departamentscities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor(force = true)
public class MatchView {
    private String round;
    private String date;
    private String time;
    private String team1;
    private String team2;
    private org.datasource.mongodb.views.departamentscities.ScoreView score;
}