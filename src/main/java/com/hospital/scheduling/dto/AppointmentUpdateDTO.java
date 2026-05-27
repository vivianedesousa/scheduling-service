package com.hospital.scheduling.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentUpdateDTO {

    private Long id;
    private LocalDateTime scheduledAt;
    private String description;
}
