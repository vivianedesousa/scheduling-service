package com.hospital.scheduling.kafka.event;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentCancelledEvent {

    private Long id;
    private String description;
    private LocalDateTime scheduledAt;

}

