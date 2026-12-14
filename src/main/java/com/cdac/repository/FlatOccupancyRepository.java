package com.cdac.repository;

import java.util.Optional;

import com.cdac.entities.FlatOccupancy;

public interface FlatOccupancyRepository {

	Optional<FlatOccupancy> findByResident_ResidentIdAndActiveTrue(Long residentId);

}
