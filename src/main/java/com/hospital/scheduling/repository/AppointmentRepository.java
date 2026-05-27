package com.hospital.scheduling.repository;
import com.hospital.scheduling.model.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface AppointmentRepository extends JpaRepository<AppointmentEntity, Long> {
}
