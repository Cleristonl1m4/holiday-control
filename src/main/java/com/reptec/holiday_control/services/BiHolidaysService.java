package com.reptec.holiday_control.services;

import com.reptec.holiday_control.domain.BiHolidays;
import com.reptec.holiday_control.domain.BiHolidaysResponseDTO;
import com.reptec.holiday_control.repositories.BiHolidaysReppository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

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
}
