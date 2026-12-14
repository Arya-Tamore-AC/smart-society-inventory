package com.cdac.resident.controller;

import java.math.BigDecimal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cdac.resident.dto.ResidentDashboardDTO;

@Controller
@RequestMapping("/resident")
public class ResidentDashboardController {

	@GetMapping("/dashboard")
	public String showDashboard(Model model) {
	    ResidentDashboardDTO dashboard = new ResidentDashboardDTO(
	        "Rahul Sharma",
	        "A-101",
	        2L,
	        3L
	    );

	    model.addAttribute("dashboard", dashboard);
	    return "resident/dashboard";
	}
}