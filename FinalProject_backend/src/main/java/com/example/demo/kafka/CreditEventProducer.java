package com.example.demo.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class CreditEventProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public CreditEventProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishCreditCreated(String creditId) {
        kafkaTemplate.send("credit-events", "CREDIT_CREATED:" + creditId);
    }
}

