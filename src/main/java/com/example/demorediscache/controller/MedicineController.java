package com.example.demorediscache.controller;

import com.example.demorediscache.dto.MedicineUpdateDTO;
import com.example.demorediscache.entity.Medicine;
import com.example.demorediscache.service.MedicineService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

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

    @PutMapping("/{id}")
    public Medicine updateMedicine(
            @PathVariable Long id,
            @RequestBody MedicineUpdateDTO dto
    ){
        return medicineService.update(id, dto);
    }

}