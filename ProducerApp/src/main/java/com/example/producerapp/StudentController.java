package com.example.producerapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private KafkaTemplate<String, Student> kafkaTemplate;

    @PostMapping
    public String sendStudent(@RequestBody Student student) {
        // Gửi object student sang Kafka
        kafkaTemplate.send("student-topic", student);
        return "Sent student: " + student.getName();
    }
}
