package com.smartward.smartward.controller;

import com.smartward.smartward.entity.Insurance;
import com.smartward.smartward.service.InsuranceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/insurance")
public class InsuranceController {

    private final InsuranceService service;

    public InsuranceController(InsuranceService service) {
        this.service = service;
    }

    @PostMapping
    public Insurance create(@RequestBody Insurance insurance) {
        return service.createInsurance(insurance);
    }

    @GetMapping("/{type}")
    public List<Insurance> getByType(@PathVariable String type) {
        return service.getByInsuranceType(type);
    }
}