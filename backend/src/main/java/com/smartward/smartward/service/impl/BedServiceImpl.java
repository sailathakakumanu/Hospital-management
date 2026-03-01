package com.smartward.smartward.service.impl;

import com.smartward.smartward.entity.Bed;
import com.smartward.smartward.entity.Ward;
import com.smartward.smartward.repository.BedRepository;
import com.smartward.smartward.repository.WardRepository;
import com.smartward.smartward.service.BedService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BedServiceImpl implements BedService {

    private final BedRepository bedRepository;
    private final WardRepository wardRepository;

    public BedServiceImpl(BedRepository bedRepository, WardRepository wardRepository) {
        this.bedRepository = bedRepository;
        this.wardRepository = wardRepository;
    }

    @Override
    public Bed createBed(Long wardId, Bed bed) {

        Ward ward = wardRepository.findById(wardId)
                .orElseThrow(() -> new RuntimeException("Ward not found"));

        long currentBeds = bedRepository.countByWard_Id(wardId);

        if (currentBeds >= ward.getTotalCapacity()) {
            throw new RuntimeException("Ward capacity exceeded");
        }

        bed.setWard(ward);
        bed.setStatus("AVAILABLE");

        return bedRepository.save(bed);
    }

    @Override
    public List<Bed> getBedsByWard(Long wardId) {
        return bedRepository.findByWard_Id(wardId);
    }

    @Override
    public Bed markMaintenance(Long bedId) {

        Bed bed = bedRepository.findById(bedId)
                .orElseThrow(() -> new RuntimeException("Bed not found"));

        if ("OCCUPIED".equals(bed.getStatus())) {
            throw new RuntimeException("Cannot mark occupied bed as maintenance");
        }

        bed.setStatus("MAINTENANCE");
        return bedRepository.save(bed);
    }

    @Override
    public Bed releaseMaintenance(Long bedId) {

        Bed bed = bedRepository.findById(bedId)
                .orElseThrow(() -> new RuntimeException("Bed not found"));

        if (!"MAINTENANCE".equals(bed.getStatus())) {
            throw new RuntimeException("Bed is not under maintenance");
        }

        bed.setStatus("AVAILABLE");
        return bedRepository.save(bed);
    }
}