package org.j4di.integration.views;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface FB_DIM_CALENDAR_Repository extends JpaRepository<FB_DIM_CALENDAR, LocalDate> {

    @Query("SELECT o FROM FB_DIM_CALENDAR o")
    List<FB_DIM_CALENDAR> get_FB_DIM_CALENDAR();
}