package com.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class MobileProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public MobileProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(MobileEvent event) {
        kafkaTemplate.send(
                "mobile-topic", event
        );
        System.out.println("Publish the Mobile Event :" + event);
    }
}
