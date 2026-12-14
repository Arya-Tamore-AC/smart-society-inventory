package com.cdac.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cdac.entities.FlatOccupancy;

@Repository
public interface FlatOccupancyRepository extends JpaRepository<FlatOccupancy, Long> {

    Optional<FlatOccupancy> findByResident_ResidentIdAndActiveTrue(Long residentId);

    List<FlatOccupancy> findByFlat_FlatIdAndActiveTrue(Long flatId);

    boolean existsByFlat_FlatIdAndActiveTrue(Long flatId);
}