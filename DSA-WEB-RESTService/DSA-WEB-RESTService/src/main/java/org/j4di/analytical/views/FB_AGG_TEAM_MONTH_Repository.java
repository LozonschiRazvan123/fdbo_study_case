package org.j4di.analytical.views;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FB_AGG_TEAM_MONTH_Repository
        extends JpaRepository<FB_AGG_TEAM_MONTH, FB_AGG_TEAM_MONTH_ID> {

    @Query("SELECT f FROM FB_AGG_TEAM_MONTH f")
    List<FB_AGG_TEAM_MONTH> get_FB_AGG_TEAM_MONTH();
}