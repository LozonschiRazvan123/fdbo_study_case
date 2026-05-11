package org.j4di.visualisation.olap.analytical.views.round_result;

public record OLAP_FB_ROUND_RESULT(
        String round,
        String result,
        Integer noMatches,
        Integer totalGoals
) {}