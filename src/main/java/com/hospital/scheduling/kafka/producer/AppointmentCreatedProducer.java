package com.hospital.scheduling.kafka.producer;

import com.hospital.scheduling.kafka.event.AppointmentCreatedEvent;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class AppointmentCreatedProducer {
    private final KafkaTemplate<String, AppointmentCreatedEvent> kafkaTemplate;

    public AppointmentCreatedProducer(KafkaTemplate<String, AppointmentCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendAppointmentCreatedEvent(AppointmentCreatedEvent createdEvent) {

        try {

            kafkaTemplate.send("appointment-created-topic", createdEvent);

            System.out.println(
                    "AppointmentCreatedEvent sent to Kafka successfully"
                            + createdEvent.getId()
            );

        } catch (Exception erroKafka) {

            System.out.println(
                    "Error sending message to kafka broker:" + erroKafka.getMessage()
            );
        }
    }
}


