package com.cdac.resident.controller;

import java.security.Principal;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.cdac.authentication.entities.User;
import com.cdac.entities.FlatOccupancy;
import com.cdac.entities.Resident;
import com.cdac.resident.service.ResidentProfileService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/resident")
@RequiredArgsConstructor
public class ResidentProfileController {

    private final ResidentProfileService profileService;

    @GetMapping("/profile")
    public String showProfile(Model model, Principal principal) {
        String username = (principal != null) ? principal.getName() : null;
        User user = profileService.getDefaultOrLoggedInUser(username);

        Optional<Resident> residentOpt = profileService.getResidentByUserId(user.getUserId());
        FlatOccupancy occupancy = residentOpt
                .flatMap(r -> profileService.getActiveOccupancy(r.getResidentId()))
                .orElse(null);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd MMM yyyy");

        model.addAttribute("userId", user.getUserId());
        model.addAttribute("fullName", residentOpt.map(Resident::getFullName).orElse(user.getUsername()));
        model.addAttribute("username", user.getUsername());
        model.addAttribute("email", user.getEmail());
        model.addAttribute("mobile", residentOpt.map(Resident::getMobile).orElse(user.getPhone()));
        model.addAttribute("memberSince", user.getCreatedAt() != null ? user.getCreatedAt().format(fmt) : "-");

        if (occupancy != null) {
            model.addAttribute("flatNumber", occupancy.getFlat().getFlatNumber() + " (" + occupancy.getFlat().getFlatType() + ")");
            model.addAttribute("occupancyType", occupancy.getOccupancyType().name());
            model.addAttribute("moveInDate", occupancy.getStartDate().format(fmt));
        } else {
            model.addAttribute("flatNumber", "Not Assigned");
            model.addAttribute("occupancyType", "RESIDENT");
            model.addAttribute("moveInDate", "-");
        }

        return "resident/profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(@RequestParam Long userId,
                                @RequestParam String fullName,
                                @RequestParam String email,
                                @RequestParam String mobile,
                                RedirectAttributes redirectAttributes) {
        profileService.updateProfile(userId, fullName, email, mobile);
        redirectAttributes.addFlashAttribute("successMsg", "Profile updated successfully!");
        return "redirect:/resident/profile";
    }
}