package com.tetkafka.test.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    @KafkaListener(topics = "teacher", groupId = "analytics-service")
    public void consume(String message) {
        System.out.println("Received message: " + message);
    }

}
