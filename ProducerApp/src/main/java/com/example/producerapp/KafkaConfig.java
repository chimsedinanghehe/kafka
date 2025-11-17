package com.example.producerapp;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {
    @Bean
    public NewTopic topic() {
        // Tên topic: "student-topic", Partitions: 3, Replicas: 3 (Quan trọng)
        return TopicBuilder.name("student-topic")
                .partitions(3)
                .replicas(3)
                .build();
    }
}
