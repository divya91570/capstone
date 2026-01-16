

package com.example.demo.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class CreditEventConsumer {

    @KafkaListener(topics = "credit-events", groupId = "finalproject-group")
    public void consume(String message) {
        System.out.println("Kafka event received: " + message);
    }
}
