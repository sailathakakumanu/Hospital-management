package com.smartward.smartward.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Bed {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bedNumber;  // B1, B2

    private String status;     // AVAILABLE, OCCUPIED, MAINTENANCE

    @ManyToOne
    @JoinColumn(name = "ward_id")
    private Ward ward;
}