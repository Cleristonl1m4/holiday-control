package com.reptec.holiday_control.controllers;

import com.reptec.holiday_control.domain.BiHolidays;
import com.reptec.holiday_control.domain.BiHolidaysRequestDTO;
import com.reptec.holiday_control.domain.BiHolidaysResponseDTO;
import com.reptec.holiday_control.services.BiHolidaysService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

@RestController
@RequestMapping("api")
@CrossOrigin(origins = "*")
public class BiHolidaysController {

    @Autowired
    private BiHolidaysService biHolidaysService;

    @GetMapping
    public ResponseEntity<List<BiHolidaysResponseDTO>> getAll(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10")  int size) {
        List<BiHolidaysResponseDTO> allBiHolidays = this.biHolidaysService.getAll(page,size);
        return  ResponseEntity.ok(allBiHolidays);
    }

    @PostMapping
    public ResponseEntity<BiHolidays> postBiHolidays(@RequestParam int year, @RequestParam int month, @RequestParam int day) {
        BiHolidays biHolidays = this.biHolidaysService.crateholiday(year,month,day);
        return  ResponseEntity.ok(biHolidays);
    }

    @DeleteMapping("delete")
    public ResponseEntity<String> deleteBiHolidays(@RequestParam String data) {
        try {
            LocalDate date = LocalDate.parse(data);
            biHolidaysService.deleteBiHoliday(date);
            return ResponseEntity.ok("Data deletada com sucesso: " + data);
        } catch (DateTimeParseException e) {
            return ResponseEntity.badRequest().body("Formato de data inválido. Use YYYY-MM-DD");
        }
    }

}
