package com.reptec.holiday_control.domain;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

import static java.time.LocalDate.*;

@Entity
@Table(name = "BI_FERIADOS")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BiHolidays {
    @Id
    @Column(name = "DATA_FERIADO")
    private LocalDate date;

}
