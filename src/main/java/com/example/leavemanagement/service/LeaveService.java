package com.example.leavemanagement.service;

import com.example.leavemanagement.dto.LeaveRequestDto;
import com.example.leavemanagement.entity.*;
import com.example.leavemanagement.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;
import java.util.List;

@Service
public class LeaveService {

    private final LeaveRequestRepository leaves;
    private final EmployeeRepository employees;

    public LeaveService(LeaveRequestRepository leaves,
                        EmployeeRepository employees) {
        this.leaves = leaves;
        this.employees = employees;
    }

    public LeaveRequest apply(String email, LeaveRequestDto dto) {
        if (dto.startDate().isBefore(LocalDate.now())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Start date cannot be in the past");
        }

        if (dto.endDate().isBefore(dto.startDate())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "End date must be on or after start date");
        }

        Employee employee = employees.findByEmail(email)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Employee not found"));

        LeaveRequest leave = new LeaveRequest();
        leave.setEmployee(employee);
        leave.setStartDate(dto.startDate());
        leave.setEndDate(dto.endDate());
        leave.setReason(dto.reason().trim());
        leave.setStatus(LeaveStatus.PENDING);

        return leaves.save(leave);
    }

    public List<LeaveRequest> history(String email) {
        return leaves.findByEmployeeEmailOrderByCreatedAtDesc(email);
    }

    public List<LeaveRequest> all() {
        return leaves.findAllByOrderByCreatedAtDesc();
    }

    public LeaveRequest decide(Long id, boolean approve, String remark) {
        LeaveRequest leave = leaves.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Leave request not found"));

        if (leave.getStatus() != LeaveStatus.PENDING) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Only pending requests can be reviewed");
        }

        leave.setStatus(approve ? LeaveStatus.APPROVED : LeaveStatus.REJECTED);
        leave.setAdminRemark(remark);

        return leaves.save(leave);
    }
}
