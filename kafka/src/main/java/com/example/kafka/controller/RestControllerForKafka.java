package com.example.kafka.controller;

import com.example.kafka.service.Producer;


@RestController
@RequestMapping("/api/kafka")
public class RestControllerForKafka {

    private final Producer producer;

    public RestControllerForKafka(Producer producer) {
        this.producer = producer;
    }

    @PostMapping("/publish")
    public String sendMessage(@RequestParam("message") String message) {
        producer.sendMessage(message);
        return "Message sent to Kafka topic successfully!";
    }
}
