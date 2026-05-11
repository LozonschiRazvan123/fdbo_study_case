package org.j4di.integration.views;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FB_DIM_TEAMS_Repository extends JpaRepository<FB_DIM_TEAMS, Long> {

    @Query("SELECT o FROM FB_DIM_TEAMS o")
    List<FB_DIM_TEAMS> get_FB_DIM_TEAMS();
}