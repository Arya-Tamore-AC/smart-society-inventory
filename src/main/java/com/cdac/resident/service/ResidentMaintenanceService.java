package com.cdac.resident.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cdac.authentication.entities.User;
import com.cdac.entities.FlatOccupancy;
import com.cdac.entities.MaintenanceBill;
import com.cdac.entities.Resident;
import com.cdac.entities.enums.BillStatus;
import com.cdac.repository.FlatOccupancyRepository;
import com.cdac.repository.MaintenanceBillRepository;
import com.cdac.repository.ResidentRepository;
import com.cdac.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResidentMaintenanceService {

    private final UserRepository userRepository;
    private final ResidentRepository residentRepository;
    private final FlatOccupancyRepository occupancyRepository;
    private final MaintenanceBillRepository billRepository;

    public User getCurrentUser(String username) {
        if (username != null) {
            return userRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("User not found: " + username));
        }
        return userRepository.findAll().stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No users found in database."));
    }

    public Optional<Resident> getResident(Long userId) {
        return residentRepository.findByUser_UserId(userId);
    }

    public Optional<FlatOccupancy> getActiveOccupancy(Long residentId) {
        return occupancyRepository.findByResident_ResidentIdAndActiveTrue(residentId);
    }

    public List<MaintenanceBill> getBillsForFlat(Long flatId) {
        return billRepository.findByFlat_FlatIdOrderByBillMonthDesc(flatId);
    }

    public BigDecimal calculateTotalDue(List<MaintenanceBill> bills) {
        return bills.stream()
                .filter(b -> b.getStatus() != BillStatus.PAID)
                .map(MaintenanceBill::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Transactional
    public void payBill(Long billId) {
        MaintenanceBill bill = billRepository.findById(billId)
                .orElseThrow(() -> new RuntimeException("Bill not found with ID: " + billId));
        bill.setStatus(BillStatus.PAID);
        billRepository.save(bill);
    }
}