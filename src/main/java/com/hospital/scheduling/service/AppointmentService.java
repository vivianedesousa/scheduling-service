package com.hospital.scheduling.service;

import com.hospital.scheduling.dto.*;

import com.hospital.scheduling.exception.AppointmentNotFoundException;

import com.hospital.scheduling.kafka.event.AppointmentCancelledEvent;
import com.hospital.scheduling.kafka.event.AppointmentCreatedEvent;
import com.hospital.scheduling.kafka.event.AppointmentFinalizedEvent;
import com.hospital.scheduling.kafka.event.AppointmentUpdatedEvent;
import com.hospital.scheduling.kafka.producer.AppointmentCancelledProducer;
import com.hospital.scheduling.kafka.producer.AppointmentCreatedProducer;
import com.hospital.scheduling.kafka.producer.AppointmentFinalizedProducer;
import com.hospital.scheduling.kafka.producer.AppointmentUpdateProducer;

import com.hospital.scheduling.model.AppointmentEntity;
import com.hospital.scheduling.model.Status;

import com.hospital.scheduling.repository.AppointmentRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.Authentication;

import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
@Service
public class AppointmentService {
    @Autowired
    private AppointmentRepository appointmentRepository;
    @Autowired
    private AppointmentCreatedProducer appointmentProducer;
    @Autowired
    private AppointmentUpdateProducer appointmentUpdateProducer;
    @Autowired
    private AppointmentFinalizedProducer appointmentFinalizedProducer;
    @Autowired
    private AppointmentCancelledProducer appointmentCancelledProducer;

    @Transactional
    public AppointmentResponseDTO createAppointment(AppointmentRequestDTO appointmentRequestDTO) {
        AppointmentEntity appointmentEntity = new AppointmentEntity();
        appointmentEntity.setScheduledAt(appointmentRequestDTO.getScheduledAt());
        appointmentEntity.setDescription(appointmentRequestDTO.getDescription());
        appointmentEntity.setPatientName(appointmentRequestDTO.getPatientName());
        appointmentEntity.setProfessionalName(appointmentRequestDTO.getProfessionalName());
        appointmentEntity.setProfessionalSpecialty(appointmentRequestDTO.getProfessionalSpecialty());
        appointmentEntity.setStatus(Status.SCHEDULED);
        AppointmentEntity saved = appointmentRepository.save(appointmentEntity);
        AppointmentCreatedEvent event =
                new AppointmentCreatedEvent(
                        saved.getId(),
                        saved.getPatientName(),
                        saved.getProfessionalName(),
                        saved.getProfessionalSpecialty(),
                        saved.getDescription(),
                        saved.getScheduledAt()
                );

        appointmentProducer.sendAppointmentCreatedEvent(event);

        return new AppointmentResponseDTO(
                saved.getId(),
                saved.getScheduledAt(),
                saved.getDescription(),
                saved.getPatientName(),
                saved.getProfessionalName(),
                saved.getProfessionalSpecialty(),
                saved.getStatus()
        );
    }

    @Transactional
    public AppointmentResponseDTO updateAppointment(AppointmentUpdateDTO appointmentUpdateDTO) {
        Optional<AppointmentEntity> appointmentEntityOptional =
                appointmentRepository.findById(appointmentUpdateDTO.getId());
        if (appointmentEntityOptional.isEmpty()) {
            throw new AppointmentNotFoundException("\"Appointment not found for update. Please try again.\"");
        }
        appointmentEntityOptional.get().setScheduledAt(appointmentUpdateDTO.getScheduledAt());
        appointmentEntityOptional.get().setDescription(appointmentUpdateDTO.getDescription());
        appointmentEntityOptional.get().setStatus(Status.SCHEDULED);
        AppointmentEntity saved = appointmentRepository.save(appointmentEntityOptional.get());
        AppointmentUpdatedEvent updatedEvent =
                new AppointmentUpdatedEvent(
                        saved.getId(),
                        saved.getDescription(),
                        saved.getScheduledAt());

        appointmentUpdateProducer.sendAppointmentUpdateProducer(updatedEvent);
        return new AppointmentResponseDTO(
                saved.getId(),
                saved.getScheduledAt(),
                saved.getDescription(),
                saved.getPatientName(),
                saved.getProfessionalName(),
                saved.getProfessionalSpecialty(),
                saved.getStatus());
    }


    @Transactional
    public AppointmentResponseDTO cancelAppointment(CancelAppointmentRequestDTO cancelDTO) {
        Optional<AppointmentEntity> appointmentEntityOptional =
                appointmentRepository.findById(cancelDTO.getId());
        if (appointmentEntityOptional.isEmpty()) {
            throw new AppointmentNotFoundException("\"Appointment cannot be cancelled because it does not exist.\"");
        }
        appointmentEntityOptional.get().setDescription(cancelDTO.getDescription());
        appointmentEntityOptional.get().setStatus(Status.CANCELLED);
        AppointmentEntity saved = appointmentRepository.save(appointmentEntityOptional.get());
        AppointmentCancelledEvent cancelledEvent =
                new AppointmentCancelledEvent(
                        saved.getId(),
                        saved.getDescription(),
                        saved.getScheduledAt());

        appointmentCancelledProducer.sendAppointmentCancelledEvent(cancelledEvent);
        return new AppointmentResponseDTO(
                saved.getId(),
                saved.getScheduledAt(),
                saved.getDescription(),
                saved.getPatientName(),
                saved.getProfessionalName(),
                saved.getProfessionalSpecialty(),
                saved.getStatus());
    }

    @Transactional
    public AppointmentResponseDTO finalizeAppointment(FinalizeAppointmentResquestDTO finalizeAppointmentResquestDTO) {
        Optional<AppointmentEntity> appointmentEntityOptional = appointmentRepository.findById(finalizeAppointmentResquestDTO.getId());
        if (appointmentEntityOptional.isEmpty()) {
            throw new AppointmentNotFoundException("\"Appointment  cannot be finalizer because it does not exist.\"");
        }
        appointmentEntityOptional.get().setDescription(finalizeAppointmentResquestDTO.getDescription());
        appointmentEntityOptional.get().setStatus(Status.COMPLETED);
        AppointmentEntity saved = appointmentRepository.save(appointmentEntityOptional.get());
        AppointmentFinalizedEvent finalizedEvent =
                new AppointmentFinalizedEvent(
                        saved.getId(),
                        saved.getDescription()
                );
        appointmentFinalizedProducer.sendAppointmentFinalizedEvent(finalizedEvent);
        return new AppointmentResponseDTO(
                saved.getId(),
                saved.getScheduledAt(),
                saved.getDescription(),
                saved.getPatientName(),
                saved.getProfessionalName(),
                saved.getProfessionalSpecialty(),
                saved.getStatus()
        );

    }

    public AppointmentResponseDTO getAppointmentById(
            AppointmentResponseDTO appointmentResponseDTO,
            Authentication authentication) {
        Optional<AppointmentEntity> appointmentEntityOptional =
                appointmentRepository.findById(appointmentResponseDTO.getId());
        if (appointmentEntityOptional.isEmpty()) {
            throw new AppointmentNotFoundException("Appointment not found. Please try again.");
        }

        AppointmentEntity appointmentEntity = appointmentEntityOptional.get();
        return new AppointmentResponseDTO(
                appointmentEntity.getId(),
                appointmentEntity.getScheduledAt(),
                appointmentEntity.getDescription(),
                appointmentEntity.getPatientName(),
                appointmentEntity.getProfessionalName(),
                appointmentEntity.getProfessionalSpecialty(),
                appointmentEntity.getStatus()
        );
    }

    public List<AppointmentResponseDTO> getAllAppointments() {
        List<AppointmentEntity> appointmentEntityList = appointmentRepository.findAll();
        List<AppointmentResponseDTO> responseDTOS = new ArrayList<>();
        for (AppointmentEntity appointmentEntity : appointmentEntityList) {
            AppointmentResponseDTO dto =
                    new AppointmentResponseDTO(
                            appointmentEntity.getId(),
                            appointmentEntity.getScheduledAt(),
                            appointmentEntity.getDescription(),
                            appointmentEntity.getPatientName(),
                            appointmentEntity.getProfessionalName(),
                            appointmentEntity.getProfessionalSpecialty(),
                            appointmentEntity.getStatus()
                    );

            responseDTOS.add(dto);
        }
        return responseDTOS;
    }
}