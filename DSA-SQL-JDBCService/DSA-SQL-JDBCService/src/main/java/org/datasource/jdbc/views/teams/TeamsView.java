package org.datasource.jdbc.views.teams;

import lombok.Value;

@Value
public class TeamsView {
    private Integer teamApiId;
    private Integer teamFifaApiId;
    private String teamLongName;
    private String teamShortName;
}