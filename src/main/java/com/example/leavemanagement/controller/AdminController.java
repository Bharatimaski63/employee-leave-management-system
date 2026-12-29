package com.example.leavemanagement.controller;

import com.example.leavemanagement.entity.LeaveRequest;
import com.example.leavemanagement.service.LeaveService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final LeaveService service;

    public AdminController(LeaveService service) {
        this.service = service;
    }

    @GetMapping("/leaves")
    public List<LeaveRequest> allLeaves() {
        return service.all();
    }

    @PutMapping("/leaves/{id}/approve")
    public LeaveRequest approve(
            @PathVariable Long id,
            @RequestParam(defaultValue = "Approved") String remark) {
        return service.decide(id, true, remark);
    }

    @PutMapping("/leaves/{id}/reject")
    public LeaveRequest reject(
            @PathVariable Long id,
            @RequestParam(defaultValue = "Rejected") String remark) {
        return service.decide(id, false, remark);
    }
}
