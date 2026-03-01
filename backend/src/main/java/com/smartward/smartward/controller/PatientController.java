package com.smartward.smartward.controller;

import com.smartward.smartward.dto.EligibilityResponse;
import com.smartward.smartward.entity.Patient;
import com.smartward.smartward.service.PatientService;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public EligibilityResponse register(@RequestBody Patient patient) {
        return service.registerPatient(patient);
    }
    @GetMapping
public List<Patient> getAllPatients() {
    return service.getAllPatients();
}

    @GetMapping("/{id}")
    public Patient getPatient(@PathVariable Long id) {
        return service.getPatient(id);
    }

    @PostMapping("/admission/{id}")
public Patient admit(@PathVariable Long id,
                     @RequestParam String wardType) {
    return service.admitPatient(id, wardType);
}
@PostMapping("/transfer/{id}")
public Patient transfer(@PathVariable Long id,
                        @RequestParam String wardType) {
    return service.transferPatient(id, wardType);
}

@PostMapping("/discharge/{id}")
public Patient discharge(@PathVariable Long id) {
    return service.dischargePatient(id);
}
}