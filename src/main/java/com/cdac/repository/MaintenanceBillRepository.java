package com.cdac.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cdac.entities.MaintenanceBill;

@Repository
public interface MaintenanceBillRepository extends JpaRepository<MaintenanceBill, Long> {

    List<MaintenanceBill> findByFlat_FlatIdOrderByBillMonthDesc(Long flatId);
}