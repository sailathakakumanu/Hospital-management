package com.smartward.smartward.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Ward {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String wardName;     // PREMIUM-1

    private String wardType;     // ICU, GENERAL, PREMIUM

    private Integer totalCapacity;  // Admin defined limit
    private Double dailyCost;
}