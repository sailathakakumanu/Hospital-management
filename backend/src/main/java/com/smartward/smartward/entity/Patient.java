package com.smartward.smartward.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String patientId;

    private String name;
    private Integer age;
    private String gender;

    private String diagnosis;

    private String recommendedWardType;

    private Integer estimatedStayDays;

    private String insuranceStatus;  // YES / NO

    private String insuranceType;

    private String status;  // REGISTERED, ADMITTED, DISCHARGED

    private LocalDateTime admissionTime;
    private LocalDateTime dischargeTime;

    @ManyToOne
    @JoinColumn(name = "assigned_ward_id")
    private Ward assignedWard;

    @ManyToOne
    @JoinColumn(name = "assigned_bed_id")
    private Bed assignedBed;
}