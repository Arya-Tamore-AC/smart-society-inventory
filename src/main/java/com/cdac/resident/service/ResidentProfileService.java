package com.cdac.resident.service;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cdac.authentication.entities.User;
import com.cdac.entities.FlatOccupancy;
import com.cdac.entities.Resident;
import com.cdac.repository.FlatOccupancyRepository;
import com.cdac.repository.ResidentRepository;
import com.cdac.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResidentProfileService {

    private final UserRepository userRepository;
    private final ResidentRepository residentRepository;
    private final FlatOccupancyRepository occupancyRepository;

    public User getDefaultOrLoggedInUser(String username) {
        if (username != null) {
            return userRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("User not found: " + username));
        }
        // Fallback when testing without login: picks the first user in the database
        return userRepository.findAll().stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No users found in the database! Insert a user row first."));
    }

    public Optional<Resident> getResidentByUserId(Long userId) {
        return residentRepository.findByUser_UserId(userId);
    }

    public Optional<FlatOccupancy> getActiveOccupancy(Long residentId) {
        return occupancyRepository.findByResident_ResidentIdAndActiveTrue(residentId);
    }

    @Transactional
    public void updateProfile(Long userId, String fullName, String email, String mobile) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
        user.setEmail(email);
        user.setPhone(mobile);
        userRepository.save(user);

        residentRepository.findByUser_UserId(userId).ifPresent(resident -> {
            if (fullName != null && !fullName.isBlank()) {
                resident.setFullName(fullName.trim());
            }
            resident.setMobile(mobile);
            residentRepository.save(resident);
        });
    }
}