package com.reptec.holiday_control.repositories;

import com.reptec.holiday_control.domain.BiHolidays;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BiHolidaysReppository extends JpaRepository<BiHolidays, Integer> {
}
