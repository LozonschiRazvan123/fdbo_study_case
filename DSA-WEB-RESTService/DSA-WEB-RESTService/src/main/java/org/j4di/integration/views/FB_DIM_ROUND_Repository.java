package org.j4di.integration.views;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FB_DIM_ROUND_Repository extends JpaRepository<FB_DIM_ROUND, String> {

    @Query("SELECT o FROM FB_DIM_ROUND o")
    List<FB_DIM_ROUND> get_FB_DIM_ROUND();

    @Query(value = """
        SELECT
            r.round AS round,
            count(*) AS noMatches,
            sum(f.total_goals) AS totalGoals
        FROM fb_fact_matches f
        JOIN fb_dim_round r
            ON f.round = r.round
        GROUP BY r.round
        ORDER BY r.round
        """, nativeQuery = true)
    List<FB_ROUND_STATS_VIEW> get_FB_ROUND_STATS();
}
