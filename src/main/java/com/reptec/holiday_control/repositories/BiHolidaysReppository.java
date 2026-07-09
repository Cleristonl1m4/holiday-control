package com.reptec.holiday_control.repositories;

import com.reptec.holiday_control.domain.BiHolidays;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface BiHolidaysReppository extends JpaRepository<BiHolidays, LocalDate> {
    Optional<BiHolidays> findByDate(LocalDate date);

    void deleteByDate(LocalDate date);

    boolean existsByDate(LocalDate of);
}
