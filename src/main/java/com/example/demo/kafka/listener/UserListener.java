package com.example.demo.kafka.listener;

import com.example.demo.dto.message.UserEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserListener {
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "java-topic-string", groupId = "demo-group")
    public void listenString(String message) throws JsonProcessingException {
        try{
            UserEvent event = objectMapper.readValue(message, UserEvent.class);
            System.out.println("Received: " + event);
        } catch (Exception exception){
            System.out.println(exception);
        }
    }

//    @KafkaListener(topics = "java-topic-json", groupId = "demo-group")
//    public void listenJson(UserEvent event) {
//        System.out.println("Received: " + event);
//    }
}
