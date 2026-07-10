package com.reptec.holiday_control.services;

import com.reptec.holiday_control.domain.BiHolidays;
import com.reptec.holiday_control.domain.BiHolidaysResponseDTO;
import com.reptec.holiday_control.repositories.BiHolidaysReppository;
import jakarta.transaction.Transaction;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BiHolidaysService {
    @Autowired
    BiHolidaysReppository biHolidaysRepository;


    public List<BiHolidaysResponseDTO> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<BiHolidays> biHolidaysPage = this.biHolidaysRepository.findAll(pageable);
        return biHolidaysPage
                .map(event -> new BiHolidaysResponseDTO(event.getDate()))
                .stream().
                toList();
    }

    public BiHolidays crateholiday(int year,int month, int day) {
        if(biHolidaysRepository.existsByDate(LocalDate.of(year,month,day))){
            throw  new RuntimeException("Feriado já existe");
        }
        BiHolidays biHolidays = new BiHolidays();
        biHolidays.setDate(LocalDate.of(year,month,day));
        biHolidaysRepository.save(biHolidays);
        return biHolidays;
    }
    @Transactional
    public void deleteBiHoliday(LocalDate date) {
        BiHolidays biHolidays = biHolidaysRepository.findByDate(date)
                .orElseThrow(() -> new RuntimeException("Feriado não encontrada: " + date));
        biHolidaysRepository.deleteByDate(biHolidays.getDate());
    }
}
