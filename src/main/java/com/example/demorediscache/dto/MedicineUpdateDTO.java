package com.example.demorediscache.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MedicineUpdateDTO {
    private String name;
    private Double price;
    private Integer stock;
}