package com.smartward.smartward.repository;

import com.smartward.smartward.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {

    List<Insurance> findByInsuranceType(String insuranceType);
}