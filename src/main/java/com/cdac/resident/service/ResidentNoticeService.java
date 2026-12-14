package com.cdac.resident.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cdac.entities.Notice;
import com.cdac.entities.enums.NoticeStatus;
import com.cdac.repository.NoticeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResidentNoticeService {

    private final NoticeRepository noticeRepository;

    public List<Notice> getActiveNotices() {
        LocalDate today = LocalDate.now();
        return noticeRepository.findByStatusOrderByPublishDateDesc(NoticeStatus.ACTIVE)
                .stream()
                .filter(n -> n.getExpiryDate() == null || !n.getExpiryDate().isBefore(today))
                .toList();
    }
}