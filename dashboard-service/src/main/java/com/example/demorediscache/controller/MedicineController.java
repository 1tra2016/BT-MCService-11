package com.example.demorediscache.controller;

import com.example.demorediscache.dto.AlertMessage;
import com.example.demorediscache.producer.AlertPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/medicines")
@RequiredArgsConstructor
public class MedicineController {

    private final AlertPublisher publisher;

    @PostMapping
    public String importMedicine() {
        AlertMessage message = new AlertMessage("IMPORT", "Đã nhập 100 hộp Panadol");
        publisher.publish(message);
        return "Success";
    }
}