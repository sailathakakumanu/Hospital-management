package com.smartward.smartward.service;

import com.smartward.smartward.entity.Bed;

import java.util.List;

public interface BedService {

    Bed createBed(Long wardId, Bed bed);

    List<Bed> getBedsByWard(Long wardId);

    Bed markMaintenance(Long bedId);

    Bed releaseMaintenance(Long bedId);
}