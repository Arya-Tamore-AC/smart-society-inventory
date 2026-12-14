package com.cdac.resident.controller;

import java.security.Principal;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cdac.authentication.entities.User;
import com.cdac.entities.FlatOccupancy;
import com.cdac.entities.Resident;
import com.cdac.entities.Visitor;
import com.cdac.resident.service.ResidentVisitorService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/resident")
@RequiredArgsConstructor
public class ResidentVisitorController {

    private final ResidentVisitorService visitorService;

    @GetMapping("/visitors")
    public String showVisitors(Model model, Principal principal) {
        String username = (principal != null) ? principal.getName() : null;
        User user = visitorService.getCurrentUser(username);

        Optional<Resident> residentOpt = visitorService.getResident(user.getUserId());
        FlatOccupancy occupancy = residentOpt
                .flatMap(r -> visitorService.getActiveOccupancy(r.getResidentId()))
                .orElse(null);

        List<Visitor> visitors = (occupancy != null)
                ? visitorService.getVisitorsForFlat(occupancy.getFlat().getFlatId())
                : Collections.emptyList();

        long insideCount = visitors.stream().filter(v -> v.getExitTime() == null).count();
        long exitedCount = visitors.stream().filter(v -> v.getExitTime() != null).count();

        model.addAttribute("occupancy", occupancy);
        model.addAttribute("visitors", visitors);
        model.addAttribute("insideCount", insideCount);
        model.addAttribute("exitedCount", exitedCount);

        return "resident/visitors";
    }
}