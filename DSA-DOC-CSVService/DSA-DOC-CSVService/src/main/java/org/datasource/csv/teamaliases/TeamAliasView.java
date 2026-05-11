package org.datasource.csv.teamaliases;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor(force = true)
public class TeamAliasView {
	private String sourceName;
	private String canonicalName;
}