package com.smartward.smartward.service;

import com.smartward.smartward.entity.Ward;

import java.util.List;

public interface WardService {

    Ward createWard(Ward ward);

    List<Ward> getAllWards();

    Ward getWardById(Long id);
}