package com.cdac.resident.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cdac.entities.Notice;
import com.cdac.resident.service.ResidentNoticeService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/resident")
@RequiredArgsConstructor
public class ResidentNoticeController {

    private final ResidentNoticeService noticeService;

    @GetMapping("/notices")
    public String showNotices(Model model) {
        List<Notice> notices = noticeService.getActiveNotices();
        model.addAttribute("notices", notices);
        return "resident/notices";
    }
}