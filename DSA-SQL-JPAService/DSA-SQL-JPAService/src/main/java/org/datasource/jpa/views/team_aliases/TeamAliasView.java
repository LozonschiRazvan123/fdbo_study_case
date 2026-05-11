package org.datasource.jpa.views.team_aliases;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Value;
import jakarta.persistence.*;

import java.io.Serializable;

@Value
@AllArgsConstructor
@NoArgsConstructor(force = true)
@Entity
@Table(name = "TEAM_ALIASES")
@NamedQuery(name = "TeamAliasView.findAll", query = "SELECT t FROM TeamAliasView t")
public class TeamAliasView implements Serializable {

    @Id
    @Column(name = "SOURCE_NAME")
    private String sourceName;

    @Column(name = "CANONICAL_NAME")
    private String canonicalName;
}