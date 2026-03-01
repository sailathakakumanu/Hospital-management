package com.smartward.smartward.service.impl;

import com.smartward.smartward.entity.Insurance;
import com.smartward.smartward.repository.InsuranceRepository;
import com.smartward.smartward.service.InsuranceService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InsuranceServiceImpl implements InsuranceService {

    private final InsuranceRepository repository;

    public InsuranceServiceImpl(InsuranceRepository repository) {
        this.repository = repository;
    }

    @Override
    public Insurance createInsurance(Insurance insurance) {
        return repository.save(insurance);
    }

    @Override
    public List<Insurance> getByInsuranceType(String type) {
        return repository.findByInsuranceType(type);
    }
}