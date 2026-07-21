package com.example.demorediscache.service;

import com.example.demorediscache.dto.MedicineUpdateDTO;
import com.example.demorediscache.entity.Medicine;
import com.example.demorediscache.repository.MedicineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MedicineService {
    private final MedicineRepository repository;
    @Cacheable(value = "medicines", key = "#id")
    public Medicine getById(Long id){
        System.out.println("Đang truy vấn Database");
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thuốc với id: " + id));
    }

    @CacheEvict(value = "medicines", key = "#id")
    public Medicine update(Long id, MedicineUpdateDTO dto){
        Medicine medicine = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thuốc với id: " + id));

        medicine.setName(dto.getName());
        medicine.setPrice(dto.getPrice());
        medicine.setStock(dto.getStock());
        return repository.save(medicine);
    }
}