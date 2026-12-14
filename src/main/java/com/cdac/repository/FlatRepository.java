package com.cdac.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cdac.entities.Flat;
import com.cdac.entities.enums.OccupancyStatus;

@Repository
public interface FlatRepository extends JpaRepository<Flat, Long> {

    List<Flat> findByFloor_FloorId(Long floorId);

    Optional<Flat> findByFloor_FloorIdAndFlatNumber(
            Long floorId, String flatNumber);

    boolean existsByFloor_FloorIdAndFlatNumber(
            Long floorId, String flatNumber);

    List<Flat> findByOccupancyStatus(
    		OccupancyStatus occupancyStatus);

}