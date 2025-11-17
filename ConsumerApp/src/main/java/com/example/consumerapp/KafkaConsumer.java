package com.example.consumerapp;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    @KafkaListener(topics = "student-topic", groupId = "group_id_1")
    public void consume(Student student) {
        System.out.println("👉 Received Student: " + student.getName() + " (ID: " + student.getId() + ")");
    }
}