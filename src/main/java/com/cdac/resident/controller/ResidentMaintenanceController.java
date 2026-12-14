package com.cdac.resident.controller;

import java.math.BigDecimal;
import java.security.Principal;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.cdac.authentication.entities.User;
import com.cdac.entities.FlatOccupancy;
import com.cdac.entities.MaintenanceBill;
import com.cdac.entities.Resident;
import com.cdac.entities.enums.BillStatus;
import com.cdac.resident.service.ResidentMaintenanceService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/resident")
@RequiredArgsConstructor
public class ResidentMaintenanceController {

    private final ResidentMaintenanceService maintenanceService;

    @GetMapping("/maintenance")
    public String showMaintenanceBills(Model model, Principal principal) {
        String username = (principal != null) ? principal.getName() : null;
        User user = maintenanceService.getCurrentUser(username);

        Optional<Resident> residentOpt = maintenanceService.getResident(user.getUserId());
        FlatOccupancy occupancy = residentOpt
                .flatMap(r -> maintenanceService.getActiveOccupancy(r.getResidentId()))
                .orElse(null);

        List<MaintenanceBill> bills = (occupancy != null)
                ? maintenanceService.getBillsForFlat(occupancy.getFlat().getFlatId())
                : Collections.emptyList();

        BigDecimal totalDue = maintenanceService.calculateTotalDue(bills);
        long pendingCount = bills.stream().filter(b -> b.getStatus() != BillStatus.PAID).count();
        long paidCount = bills.stream().filter(b -> b.getStatus() == BillStatus.PAID).count();

        model.addAttribute("occupancy", occupancy);
        model.addAttribute("bills", bills);
        model.addAttribute("totalDue", totalDue);
        model.addAttribute("pendingCount", pendingCount);
        model.addAttribute("paidCount", paidCount);

        return "resident/maintenance";
    }

    @PostMapping("/maintenance/pay/{billId}")
    public String payMaintenanceBill(@PathVariable Long billId, RedirectAttributes redirectAttributes) {
        maintenanceService.payBill(billId);
        redirectAttributes.addFlashAttribute("successMsg", "Maintenance bill marked as PAID!");
        return "redirect:/resident/maintenance";
    }
}