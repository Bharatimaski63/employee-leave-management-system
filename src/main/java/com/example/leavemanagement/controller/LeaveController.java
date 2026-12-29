package com.example.leavemanagement.controller;

import com.example.leavemanagement.dto.LeaveRequestDto;
import com.example.leavemanagement.entity.LeaveRequest;
import com.example.leavemanagement.service.LeaveService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {

    private final LeaveService service;

    public LeaveController(LeaveService service) {
        this.service = service;
    }

    @PostMapping
    public LeaveRequest apply(
            Authentication auth,
            @Valid @RequestBody LeaveRequestDto dto) {
        return service.apply(auth.getName(), dto);
    }

    @GetMapping("/my")
    public List<LeaveRequest> myHistory(Authentication auth) {
        return service.history(auth.getName());
    }
}
