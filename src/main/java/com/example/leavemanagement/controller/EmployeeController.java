package com.example.leavemanagement.controller;

import com.example.leavemanagement.dto.RegisterRequest;
import com.example.leavemanagement.entity.Employee;
import com.example.leavemanagement.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public Employee register(@Valid @RequestBody RegisterRequest request) {
        Employee employee = service.register(request);
        employee.setPassword(null);
        return employee;
    }
}
