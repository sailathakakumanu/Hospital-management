package com.smartward.smartward.repository;

import com.smartward.smartward.entity.Bed;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BedRepository extends JpaRepository<Bed, Long> {

    List<Bed> findByWard_Id(Long wardId);

    Optional<Bed> findFirstByWard_WardTypeAndStatus(String wardType, String status);

    long countByWard_Id(Long wardId);
}