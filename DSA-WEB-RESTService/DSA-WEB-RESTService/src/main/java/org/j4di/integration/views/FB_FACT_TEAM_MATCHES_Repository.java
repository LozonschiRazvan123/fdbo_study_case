package org.j4di.integration.views;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FB_FACT_TEAM_MATCHES_Repository extends JpaRepository<FB_FACT_TEAM_MATCHES, java.util.Date> {

    @Query(value = "SELECT * FROM fb_fact_team_matches", nativeQuery = true)
    List<FB_FACT_TEAM_MATCHES> get_FB_FACT_TEAM_MATCHES();
}