package com.hospital.scheduling.dto;

import com.hospital.scheduling.model.Status;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentResponseDTO {

    private Long id;
    private LocalDateTime scheduledAt;
    private String description;
    private String patientName;
    private String professionalName;
    private String professionalSpecialty;
    private Status status;
}
