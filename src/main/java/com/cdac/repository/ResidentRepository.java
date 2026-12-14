package com.cdac.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cdac.entities.Resident;
import com.cdac.entities.enums.ResidentType;

@Repository
public interface ResidentRepository extends JpaRepository<Resident, Long> {

    Optional<Resident> findByUser_UserId(Long userId);

    List<Resident> findByResidentType(ResidentType residentType);

    Optional<Resident> findByUser_Email(String email);

    boolean existsByUser_UserId(Long userId);

}