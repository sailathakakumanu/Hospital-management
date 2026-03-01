package com.smartward.smartward.controller;

import com.smartward.smartward.entity.Bed;
import com.smartward.smartward.service.BedService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/beds")
public class BedController {

    private final BedService bedService;

    public BedController(BedService bedService) {
        this.bedService = bedService;
    }

    @PostMapping("/{wardId}")
    public Bed createBed(@PathVariable Long wardId, @RequestBody Bed bed) {
        return bedService.createBed(wardId, bed);
    }

    @GetMapping("/ward/{wardId}")
    public List<Bed> getBeds(@PathVariable Long wardId) {
        return bedService.getBedsByWard(wardId);
    }

    @PutMapping("/{bedId}/maintenance")
    public Bed markMaintenance(@PathVariable Long bedId) {
        return bedService.markMaintenance(bedId);
    }

    @PutMapping("/{bedId}/release")
    public Bed releaseMaintenance(@PathVariable Long bedId) {
        return bedService.releaseMaintenance(bedId);
    }
}