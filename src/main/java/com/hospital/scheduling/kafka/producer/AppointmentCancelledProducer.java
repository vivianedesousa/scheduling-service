package com.hospital.scheduling.kafka.producer;

import com.hospital.scheduling.kafka.event.AppointmentCancelledEvent;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class AppointmentCancelledProducer {
    KafkaTemplate<String, AppointmentCancelledEvent> kafkaTemplate;

    public AppointmentCancelledProducer(KafkaTemplate<String, AppointmentCancelledEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendAppointmentCancelledEvent(AppointmentCancelledEvent cancelledEvent) {

        try {

            kafkaTemplate.send("appointment-cancelled-topic", cancelledEvent);

            System.out.println(
                    "AppointmentCancelledEvent sent to Kafka successfully"
                            + cancelledEvent.getId()
            );

        } catch (Exception erroKafka) {

            System.out.println(
                    "Erro sending message to kafka broker:" + erroKafka
            );
        }
    }
}