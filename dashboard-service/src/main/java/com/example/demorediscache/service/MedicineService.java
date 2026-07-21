package com.example.demorediscache.service;

import com.example.demorediscache.entity.Medicine;
import com.example.demorediscache.repository.MedicineRepository;
import lombok.RequiredArgsConstructor;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class MedicineService {

    private final MedicineRepository repository;
    private final RedissonClient redissonClient;

    @Transactional
    public String sellMedicine(Long medicineId){

        String lockKey = "lock:medicine:" + medicineId;

        RLock lock = redissonClient.getLock(lockKey);

        boolean locked = false;

        try{

            locked = lock.tryLock(
                    3,
                    5,
                    TimeUnit.SECONDS);

            if(!locked){
                return "Không lấy được lock";
            }

            Medicine medicine =
                    repository.findById(medicineId)
                            .orElseThrow(() -> new RuntimeException(
                                    "Không tìm thấy thuốc có id = " + medicineId));

            if(medicine.getStock() <= 0){
                return "Hết thuốc";
            }

            medicine.setStock(
                    medicine.getStock()-1);

            repository.save(medicine);

            Thread.sleep(3000);

            return "Mua thành công";

        }catch (InterruptedException e){

            Thread.currentThread().interrupt();

            return "Bị ngắt";

        }finally{

            if(locked && lock.isHeldByCurrentThread()){
                lock.unlock();
            }
        }
    }
}