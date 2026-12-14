//package com.cdac.resident.service;
//
//import java.util.Optional;
//
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import com.cdac.authentication.entities.User;
//import com.cdac.entities.FlatOccupancy;
//import com.cdac.entities.Resident;
//import com.cdac.repository.FlatOccupancyRepository;
//import com.cdac.repository.ResidentRepository;
//import com.cdac.repository.UserRepository;
//
//import lombok.RequiredArgsConstructor;
//
//@Service
//@RequiredArgsConstructor
//public class ResidentProfileService {
//
//    private final UserRepository userRepository;
//    private final ResidentRepository residentRepository;
//    private final FlatOccupancyRepository occupancyRepository;
//
//    public User getUserById(Long userId) {
//        return userRepository.findById(userId)
//                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
//    }
//
//    public User getUserByUsername(String username) {
//        return userRepository.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("User not found: " + username));
//    }
//
//    public Optional<Resident> getResidentByUserId(Long userId) {
//        return residentRepository.findByUser_UserId(userId);
//    }
//
//    public Optional<FlatOccupancy> getActiveOccupancy(Long residentId) {
//        return occupancyRepository.findByResident_ResidentIdAndActiveTrue(residentId);
//    }
//
//    @Transactional
//    public void updateProfile(Long userId, String fullName, String email, String mobile) {
//        User user = getUserById(userId);
//        user.setEmail(email);
//        user.setPhone(mobile);
//        userRepository.save(user);
//
//        residentRepository.findByUser_UserId(userId).ifPresent(resident -> {
//            if (fullName != null && !fullName.isBlank()) {
//                resident.setFullName(fullName.trim());
//            }
//            resident.setMobile(mobile);
//            residentRepository.save(resident);
//        });
//    }
//}