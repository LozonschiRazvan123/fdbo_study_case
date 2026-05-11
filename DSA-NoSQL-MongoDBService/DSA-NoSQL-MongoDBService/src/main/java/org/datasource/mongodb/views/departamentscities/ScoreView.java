package org.datasource.mongodb.views.departamentscities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor(force = true)
public class ScoreView {
    private List<Integer> ht;
    private List<Integer> ft;
}