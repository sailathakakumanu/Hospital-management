package com.smartward.smartward.service;

import com.smartward.smartward.dto.EligibilityResponse;
import com.smartward.smartward.entity.Patient;
import java.util.*;
public interface PatientService {

    EligibilityResponse registerPatient(Patient patient);

    Patient getPatient(Long id);
    Patient admitPatient(Long patientId, String selectedWardType);
    Patient transferPatient(Long patientId, String newWardType);
    Patient dischargePatient(Long patientId);
    List<Patient> getAllPatients();
}