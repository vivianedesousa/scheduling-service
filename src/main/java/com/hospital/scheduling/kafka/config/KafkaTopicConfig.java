package com.hospital.scheduling.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic appointmentCreatedTopic() {

        return TopicBuilder
                .name("appointment-created-topic")
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic appointmentCreatedDltTopic() {

        return TopicBuilder
                .name("appointment-created-topic.DLT")
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic appointmentUpdatedTopic() {

        return TopicBuilder
                .name("appointment-updated-topic")
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic appointmentUpdatedDltTopic() {

        return TopicBuilder
                .name("appointment-updated-topic.DLT")
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic appointmentCancelledTopic() {

        return TopicBuilder
                .name("appointment-cancelled-topic")
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic appointmentCancelledDltTopic() {

        return TopicBuilder
                .name("appointment-cancelled-topic.DLT")
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic appointmentFinalizedTopic() {

        return TopicBuilder
                .name("appointment-finalized-topic")
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic appointmentFinalizedDltTopic() {

        return TopicBuilder
                .name("appointment-finalized-topic.DLT")
                .partitions(1)
                .replicas(1)
                .build();
    }
}