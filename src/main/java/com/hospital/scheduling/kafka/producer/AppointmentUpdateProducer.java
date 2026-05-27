package com.hospital.scheduling.kafka.producer;

import com.hospital.scheduling.kafka.event.AppointmentUpdatedEvent;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class AppointmentUpdateProducer {
    private final KafkaTemplate<String, AppointmentUpdatedEvent> kafkaTemplate;

    public AppointmentUpdateProducer(KafkaTemplate<String, AppointmentUpdatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendAppointmentUpdateProducer(AppointmentUpdatedEvent updatedEvent) {

        try {

            kafkaTemplate.send("appointment-updated-topic", updatedEvent);

            System.out.println(
                    "AppointmentUpdateEvent sent to Kafka successfully"
                            + updatedEvent.getId()
            );

        } catch (Exception erroKafka) {

            System.out.println(
                    "erro sending message to kafka broker:" + erroKafka.getMessage()
            );
        }
    }
}