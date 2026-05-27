package com.hospital.scheduling.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentRequestDTO {
    @FutureOrPresent( message = "Scheduled date must be present or future")
    @NotNull(message = (" Scheduled date is required"))
    private LocalDateTime scheduledAt;

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "Patient name is required ")
    private String patientName;

    @NotBlank(message = "Professional name is required")
    private String professionalName;

    @NotBlank(message = "Professional specialty is required")
    private String professionalSpecialty;
}
