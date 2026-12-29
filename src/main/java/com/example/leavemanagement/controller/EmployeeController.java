
package com.example.leavemanagement.controller;

import com.example.leavemanagement.dto.RegisterRequest;
import com.example.leavemanagement.entity.Employee;
import com.example.leavemanagement.service.EmployeeService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(
            @Valid @RequestBody RegisterRequest request) {

        try {
            Employee employee = service.register(request);

            employee.setPassword(null);

            return ResponseEntity.ok(employee);

        } catch (ResponseStatusException ex) {

            Map<String, String> response = new HashMap<>();
            response.put("error", "Registration Failed");
            response.put("message", ex.getReason());

            return ResponseEntity.status(ex.getStatusCode())
                    .body(response);
        }
    }
}
