package com.kafka.sub_spring.service;

import com.kafka.sub_spring.model.JsonMessage;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class SubService {

    @KafkaListener(topics = "MY.TEST.TOPIC.1", groupId = "my-group-id")
    public void consume(JsonMessage eventMessage){
        System.out.println(" Message received " + eventMessage);
    }
}
