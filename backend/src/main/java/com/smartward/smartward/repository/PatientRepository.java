package com.smartward.smartward.repository;

import com.smartward.smartward.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    Patient findByPatientId(String patientId);
}