package com.reptec.holiday_control.controllers;

import com.reptec.holiday_control.domain.BiHolidaysResponseDTO;
import com.reptec.holiday_control.services.BiHolidaysService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
public class BiHolidaysController {

    @Autowired
    private BiHolidaysService biHolidaysService;

    @GetMapping
    public ResponseEntity<List<BiHolidaysResponseDTO>> getAll(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10")  int size) {
        List<BiHolidaysResponseDTO> allBiHolidays = this.biHolidaysService.getAll(page,size);
        return  ResponseEntity.ok(allBiHolidays);
    }

}
