package com.smartward.smartward.service.impl;

import com.smartward.smartward.dto.EligibilityResponse;
import com.smartward.smartward.entity.Bed;
import com.smartward.smartward.entity.Insurance;
import com.smartward.smartward.entity.Patient;
import com.smartward.smartward.entity.Ward;
import com.smartward.smartward.repository.BedRepository;
import com.smartward.smartward.repository.InsuranceRepository;
import com.smartward.smartward.repository.PatientRepository;
import com.smartward.smartward.repository.WardRepository;
import com.smartward.smartward.service.PatientService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Service
public class PatientServiceImpl implements PatientService {
    private final WardRepository wardRepository;
    private final PatientRepository patientRepository;
    private final InsuranceRepository insuranceRepository;
private final BedRepository bedRepository;
    public PatientServiceImpl(PatientRepository patientRepository,
                          InsuranceRepository insuranceRepository,
                          WardRepository wardRepository,
                          BedRepository bedRepository) {
    this.patientRepository = patientRepository;
    this.insuranceRepository = insuranceRepository;
    this.wardRepository = wardRepository;
    this.bedRepository = bedRepository;
}

    @Override
    public EligibilityResponse registerPatient(Patient patient) {

        patient.setStatus("REGISTERED");

        patientRepository.save(patient);

        return calculateEligibility(patient);
    }

    @Override
public Patient admitPatient(Long patientId, String selectedWardType) {

    Patient patient = patientRepository.findById(patientId)
            .orElseThrow(() -> new RuntimeException("Patient not found"));

    if (!"REGISTERED".equals(patient.getStatus())) {
        throw new RuntimeException("Patient already admitted or discharged");
    }

    // Find available bed
    Bed bed = bedRepository
            .findFirstByWard_WardTypeAndStatus(selectedWardType, "AVAILABLE")
            .orElseThrow(() -> new RuntimeException("No Bed Available"));

    // Assign ward and bed
    patient.setAssignedWard(bed.getWard());
    patient.setAssignedBed(bed);
    patient.setStatus("ADMITTED");
    patient.setAdmissionTime(LocalDateTime.now());

    // Update bed status
    bed.setStatus("OCCUPIED");
    bedRepository.save(bed);

    return patientRepository.save(patient);
}

@Override
public Patient transferPatient(Long patientId, String newWardType) {

    Patient patient = patientRepository.findById(patientId)
            .orElseThrow(() -> new RuntimeException("Patient not found"));

    if (!"ADMITTED".equals(patient.getStatus())) {
        throw new RuntimeException("Patient not currently admitted");
    }

    // Find available bed in new ward type
    Bed newBed = bedRepository
            .findFirstByWard_WardTypeAndStatus(newWardType, "AVAILABLE")
            .orElseThrow(() -> new RuntimeException("No Bed Available for Transfer"));

    // Free old bed
    Bed oldBed = patient.getAssignedBed();
    oldBed.setStatus("AVAILABLE");
    bedRepository.save(oldBed);

    // Assign new bed
    newBed.setStatus("OCCUPIED");
    bedRepository.save(newBed);

    patient.setAssignedWard(newBed.getWard());
    patient.setAssignedBed(newBed);

    return patientRepository.save(patient);
}
    @Override
public Patient dischargePatient(Long patientId) {

    Patient patient = patientRepository.findById(patientId)
            .orElseThrow(() -> new RuntimeException("Patient not found"));

    if (!"ADMITTED".equals(patient.getStatus())) {
        throw new RuntimeException("Patient is not admitted");
    }

    // Free bed
    Bed bed = patient.getAssignedBed();
    bed.setStatus("AVAILABLE");
    bedRepository.save(bed);

    // Update patient
    patient.setStatus("DISCHARGED");
    patient.setDischargeTime(LocalDateTime.now());

    return patientRepository.save(patient);
}
@Override
public List<Patient> getAllPatients() {
    return patientRepository.findAll();
}
    private EligibilityResponse calculateEligibility(Patient patient) {

    EligibilityResponse response = new EligibilityResponse();

    response.setRecommendedWard(patient.getRecommendedWardType());

    // Fetch ward details
    Ward ward = wardRepository
            .findByWardType(patient.getRecommendedWardType())
            .stream()
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Ward type not found"));

    double wardDailyCost = ward.getDailyCost();

    response.setWardDailyCost(wardDailyCost);

    // No insurance case
    if ("NO".equalsIgnoreCase(patient.getInsuranceStatus())) {

        response.setCoveredDays(0);
        response.setExtraDays(patient.getEstimatedStayDays());
        response.setFullyCovered(false);
        response.setInsuranceDailyLimit(0.0);
        response.setPatientDailyPayable(wardDailyCost);

        return response;
    }

    // Get insurance coverages
    List<Insurance> coverages =
            insuranceRepository.findByInsuranceType(patient.getInsuranceType());

    Insurance matchedInsurance = coverages.stream()
            .filter(i -> i.getCoveredWardType()
                    .equalsIgnoreCase(patient.getRecommendedWardType()))
            .findFirst()
            .orElse(null);

    if (matchedInsurance == null) {
        // Insurance does not cover this ward type
        response.setCoveredDays(0);
        response.setExtraDays(patient.getEstimatedStayDays());
        response.setFullyCovered(false);
        response.setInsuranceDailyLimit(0.0);
        response.setPatientDailyPayable(wardDailyCost);

        return response;
    }

    double insuranceLimit = matchedInsurance.getMaxDailyCoverageAmount();
    int coveredDays = matchedInsurance.getCoveredDays();

    response.setInsuranceDailyLimit(insuranceLimit);

    // Daily payable calculation
    double dailyPayable = 0;

    if (wardDailyCost > insuranceLimit) {
        dailyPayable = wardDailyCost - insuranceLimit;
    }

    response.setPatientDailyPayable(dailyPayable);

    int actualCoveredDays =
            Math.min(coveredDays, patient.getEstimatedStayDays());

    int extraDays =
            patient.getEstimatedStayDays() - actualCoveredDays;

    response.setCoveredDays(actualCoveredDays);
    response.setExtraDays(extraDays);
    response.setFullyCovered(dailyPayable == 0 && extraDays == 0);

    return response;
}

    @Override
    public Patient getPatient(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }
}