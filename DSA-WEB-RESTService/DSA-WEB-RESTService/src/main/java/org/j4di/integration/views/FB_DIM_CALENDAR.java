package org.j4di.integration.views;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

import java.time.LocalDate;

@Getter
@Entity
@Immutable
@Table(name = "fb_dim_calendar")
public class FB_DIM_CALENDAR {

    @Id
    @Column(name = "day_val")
    private LocalDate dayVal;

    @Column(name = "year_val")
    private Integer yearVal;

    @Column(name = "month_val")
    private Integer monthVal;

    @Column(name = "year_month")
    private String yearMonth;
}
