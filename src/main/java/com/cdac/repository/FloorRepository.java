package com.cdac.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cdac.entities.Floor;

@Repository
public interface FloorRepository extends JpaRepository<Floor, Long> {

    List<Floor> findByBuilding_BuildingId(Long buildingId);

    Optional<Floor> findByBuilding_BuildingIdAndFloorNumber(
            Long buildingId, Integer floorNumber);

    boolean existsByBuilding_BuildingIdAndFloorNumber(
            Long buildingId, Integer floorNumber);

}