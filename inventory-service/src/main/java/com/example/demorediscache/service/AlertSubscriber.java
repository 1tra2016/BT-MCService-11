package com.example.demorediscache.service;

import com.example.demorediscache.dto.AlertMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class AlertSubscriber {

    private final ObjectMapper objectMapper;

    public void receive(String json) throws Exception {

        System.out.println(json);

        AlertMessage message =
                objectMapper.readValue(json, AlertMessage.class);

        System.out.println(message.getType());
        System.out.println(message.getMessage());
    }
}