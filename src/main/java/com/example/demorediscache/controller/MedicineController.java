package com.example.demorediscache.controller;

import com.example.demorediscache.entity.Medicine;
import com.example.demorediscache.service.MedicineService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/medicines")
@RequiredArgsConstructor
public class MedicineController {

    private final MedicineService medicineService;

    @GetMapping("/{id}")
    public Medicine getMedicine(
            @PathVariable Long id){

        return medicineService.getById(id);
    }

}