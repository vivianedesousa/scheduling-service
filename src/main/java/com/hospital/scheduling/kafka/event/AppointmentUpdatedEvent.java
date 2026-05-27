package com.hospital.scheduling.kafka.event;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class AppointmentUpdatedEvent {

    private Long id;
    private String description;
    private LocalDateTime scheduledAt;
}


