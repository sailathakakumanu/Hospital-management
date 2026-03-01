package com.smartward.smartward.repository;

import com.smartward.smartward.entity.Ward;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WardRepository extends JpaRepository<Ward, Long> {

    List<Ward> findByWardType(String wardType);
}