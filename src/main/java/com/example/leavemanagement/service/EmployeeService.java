package com.example.leavemanagement.service;

import com.example.leavemanagement.dto.RegisterRequest;
import com.example.leavemanagement.entity.Employee;
import com.example.leavemanagement.entity.Role;
import com.example.leavemanagement.repository.EmployeeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmployeeService {

    private final EmployeeRepository employees;
    private final PasswordEncoder encoder;

    public EmployeeService(EmployeeRepository employees, PasswordEncoder encoder) {
        this.employees = employees;
        this.encoder = encoder;
    }

    public Employee register(RegisterRequest request) {
        if (employees.existsByEmail(request.email())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Email already registered");
        }

        Employee employee = new Employee();
        employee.setName(request.name());
        employee.setEmail(request.email());
        employee.setPassword(encoder.encode(request.password()));
        employee.setRole(Role.EMPLOYEE);

        return employees.save(employee);
    }
}
