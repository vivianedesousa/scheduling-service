package com.hospital.scheduling.kafka.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentFinalizedEvent {

    private  Long id;
    private  String description;
}
