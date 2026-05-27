package com.hospital.scheduling.kafka.producer;

import com.hospital.scheduling.kafka.event.AppointmentFinalizedEvent;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class AppointmentFinalizedProducer {
    KafkaTemplate<String, AppointmentFinalizedEvent> kafkaTemplate;

    public AppointmentFinalizedProducer(KafkaTemplate<String, AppointmentFinalizedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendAppointmentFinalizedEvent(AppointmentFinalizedEvent finalizedEvent) {

        try {

            kafkaTemplate.send("appointment-finalized-topic", finalizedEvent);

            System.out.println(
                    "AppointmentFinaledEvent sent to Kafka successfully"
                            + finalizedEvent.getId()
            );

        } catch (Exception erroKafka) {

            System.out.println(
                    "Error sending message to kafka broker:" + erroKafka.getMessage()
            );
        }
    }
}

