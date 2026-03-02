package com.tetkafka.test.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {
    @Bean
    public NewTopic patientTopic() {
        // Create topic "patient" with 3 partitions and replication factor 1
        return new NewTopic("teacher", 3, (short) 1);
    }
}
