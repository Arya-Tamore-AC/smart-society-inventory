package com.cdac.resident.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cdac.authentication.entities.User;
import com.cdac.entities.FlatOccupancy;
import com.cdac.entities.Resident;
import com.cdac.entities.Visitor;
import com.cdac.repository.FlatOccupancyRepository;
import com.cdac.repository.ResidentRepository;
import com.cdac.repository.UserRepository;
import com.cdac.repository.VisitorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResidentVisitorService {

    private final UserRepository userRepository;
    private final ResidentRepository residentRepository;
    private final FlatOccupancyRepository occupancyRepository;
    private final VisitorRepository visitorRepository;

    public User getCurrentUser(String username) {
        if (username != null) {
            return userRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("User not found: " + username));
        }
        return userRepository.findAll().stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No users found in database."));
    }

    public Optional<Resident> getResident(Long userId) {
        return residentRepository.findByUser_UserId(userId);
    }

    public Optional<FlatOccupancy> getActiveOccupancy(Long residentId) {
        return occupancyRepository.findByResident_ResidentIdAndActiveTrue(residentId);
    }

    public List<Visitor> getVisitorsForFlat(Long flatId) {
        return visitorRepository.findByFlat_FlatIdOrderByEntryTimeDesc(flatId);
    }
}