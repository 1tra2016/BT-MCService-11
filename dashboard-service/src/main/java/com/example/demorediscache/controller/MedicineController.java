package com.example.demorediscache.controller;

import com.example.demorediscache.service.MedicineService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/medicines")
@RequiredArgsConstructor
public class MedicineController {

    private final MedicineService medicineService;

    @GetMapping("/{id}/sell")
    public String sell(@PathVariable Long id){
        return medicineService.sellMedicine(id);
    }
}