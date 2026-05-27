package com.hospital.scheduling.controller;

import com.hospital.scheduling.kafka.producer.AppointmentCreatedProducer;

import com.hospital.scheduling.dto.*;

import com.hospital.scheduling.service.AppointmentService;

import com.hospital.scheduling.repository.AppointmentRepository;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/v1/api")
@Tag(
        name = "Appointments",
        description ="Endpoints responsible for managing medical appointments and appointment history."
)
public class AppointmentController {

   // private final AppointmentCreatedProducer appointmentProducer;

   private final AppointmentRepository appointmentRepository;

    private final AppointmentService appointmentService;

    public AppointmentController(
             //  AppointmentCreatedProducer appointmentProducer,
                AppointmentRepository appointmentRepository,
                AppointmentService appointmentService){
            //this.appointmentProducer = appointmentProducer;
            this.appointmentService = appointmentService;
            this.appointmentRepository = appointmentRepository;
     }

    @Operation(
            summary = "Register new appointment",
           description = "Endpoint responsible for registering medical appointments in the hospital system.")

    @PostMapping("/appointments/register")
     public ResponseEntity<AppointmentResponseDTO> createAppointment(
    @Valid @RequestBody AppointmentRequestDTO requestDTO){
            AppointmentResponseDTO responseDTO =
                   appointmentService.createAppointment(requestDTO);
           return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(responseDTO);
    }


     @Operation(
            summary = "Partially update appointment",
            description = "Endpoint responsible for partially updating an existing medical appointment."
     )
     @PatchMapping("/appointments/{id}/update")
    public ResponseEntity<AppointmentResponseDTO> updateAppointment(
                @PathVariable long id,
                @RequestBody AppointmentUpdateDTO appointmentUpdateDTO){
           appointmentUpdateDTO.setId(id);
           AppointmentResponseDTO responseDTO =
                    appointmentService.updateAppointment( appointmentUpdateDTO);
            return ResponseEntity
                   .status(HttpStatus.OK)
                    .body(responseDTO);
           }

    @Operation(
            summary = "Cancel appointment",
            description = "Endpoint responsible for cancelling an existing medical appointment."
   )

    @PatchMapping("/appointments/{id}/cancel")
       public ResponseEntity<AppointmentResponseDTO> cancelAppointment(
                @PathVariable long id,
                @RequestBody CancelAppointmentRequestDTO cancelAppointmentRequestDTO){
            cancelAppointmentRequestDTO.setId(id);
            AppointmentResponseDTO appointmentResponseDTO =
                   appointmentService.cancelAppointment(
                           cancelAppointmentRequestDTO
                    );

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(appointmentResponseDTO);
       }

    @Operation(
            summary = "Complete appointment",
            description = "Endpoint responsible for completing a medical appointment."
   )

    @PatchMapping("/appointments/{id}/complete")
        public ResponseEntity<AppointmentResponseDTO> finalizeAppointment(
                @PathVariable long id,
               @RequestBody FinalizeAppointmentResquestDTO finalizeAppointmentResquestDTO){

            finalizeAppointmentResquestDTO.setId(id);
           AppointmentResponseDTO appointmentResponseDTO =
                   appointmentService.finalizeAppointment(
                           finalizeAppointmentResquestDTO
                    );

        return ResponseEntity
                   .status(HttpStatus.OK)
                    .body(appointmentResponseDTO);
        }

      @Operation(
           summary = "Get appointment by ID",
            description = "Endpoint responsible for retrieving a medical appointment by identifier."
       )

      @GetMapping("/appointments/history/{id}")
      public ResponseEntity<AppointmentResponseDTO> getAppointmentById(
               @PathVariable long id,
               Authentication authentication) {

           AppointmentResponseDTO appointmentResponseDTO =
                  new AppointmentResponseDTO();

         appointmentResponseDTO.setId(id);

           AppointmentResponseDTO responseDTO =
                   appointmentService.getAppointmentById(
                           appointmentResponseDTO,
                          authentication
                  );

          return ResponseEntity
                  .status(HttpStatus.OK)
                   .body(responseDTO);
       }

     @Operation(
            summary = "Get appointment history",
            description = "Endpoint responsible for retrieving the appointment history."
      )
      @GetMapping("/appointments/history")
        public ResponseEntity<List<AppointmentResponseDTO>> getAllAppointments() {
           List<AppointmentResponseDTO> responseDTO =
                    appointmentService.getAllAppointments();

             return ResponseEntity
                    .status(HttpStatus.OK)
                 .body(responseDTO);

}
}

