package com.hospital.scheduling.kafka.event;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentCreatedEvent {

    private  Long id ;
    private String patientName;
    private String professionalName;
    private String professionalSpecialty;
    private String description;
    private LocalDateTime scheduledAt;
}

