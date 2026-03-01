package com.smartward.smartward.service;

import com.smartward.smartward.entity.Insurance;

import java.util.List;

public interface InsuranceService {

    Insurance createInsurance(Insurance insurance);

    List<Insurance> getByInsuranceType(String type);
}