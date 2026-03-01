package com.smartward.smartward.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Insurance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String insuranceType;        // STAR_HEALTH

    private String coveredWardType;      // ICU, GENERAL, PREMIUM

    private Integer coveredDays;         // Number of days covered

    private Double maxDailyCoverageAmount;
}