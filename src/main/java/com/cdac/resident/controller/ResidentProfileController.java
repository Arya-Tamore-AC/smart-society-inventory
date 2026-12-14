package com.cdac.resident.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/resident")
public class ResidentProfileController {

    @GetMapping("/profile")
    public String showProfile(Model model) {
        // Sample UI data so the page renders right away
        model.addAttribute("fullName", "Rahul Sharma");
        model.addAttribute("username", "rahul.sharma");
        model.addAttribute("email", "rahul.sharma@example.com");
        model.addAttribute("mobile", "9876543210");
        model.addAttribute("flatNumber", "A-101 (2BHK)");
        model.addAttribute("occupancyType", "OWNER");
        model.addAttribute("moveInDate", "01 Jan 2026");
        model.addAttribute("memberSince", "01 Jan 2026");

        return "resident/profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(@RequestParam String fullName,
                                @RequestParam String email,
                                @RequestParam String mobile,
                                RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("successMsg", "Profile updated (UI preview)!");
        return "redirect:/resident/profile";
    }
}