package com.example.demorediscache.producer;

import com.example.demorediscache.dto.AlertMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class AlertPublisher {

    private final RedisTemplate<String, String> redisTemplate;
    private final ObjectMapper objectMapper;

    public void publish(AlertMessage message) {

        String json = objectMapper.writeValueAsString(message);

        redisTemplate.convertAndSend(
                "pharmacy-alerts",
                json
        );
    }


}