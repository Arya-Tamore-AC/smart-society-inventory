package com.cdac.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cdac.entities.Notice;
import com.cdac.entities.enums.NoticeStatus;

@Repository
public interface NoticeRepository extends JpaRepository<Notice, Long> {

    List<Notice> findByStatusOrderByPublishDateDesc(NoticeStatus status);

    List<Notice> findAllByOrderByPublishDateDesc();
}