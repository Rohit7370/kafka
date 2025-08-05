package com.kafka.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MessageProducerController {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    private final String topicName = "demo-topic";

    @PostMapping("/publish")
    public String sendMessage(@RequestParam("message") String message) {
        kafkaTemplate.send(topicName, message);
        return "Message sent to Kafka topic!.. : "+topicName;
    }
}
