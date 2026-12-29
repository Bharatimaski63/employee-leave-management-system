
package com.example.leavemanagement;

import com.example.leavemanagement.entity.Employee;
import com.example.leavemanagement.entity.Role;
import com.example.leavemanagement.repository.EmployeeRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminAccountInitializer implements CommandLineRunner {

    private final EmployeeRepository employees;
    private final PasswordEncoder encoder;

    @Value("${ADMIN_NAME:}")
    private String adminName;

    @Value("${ADMIN_EMAIL:}")
    private String adminEmail;

    @Value("${ADMIN_PASSWORD:}")
    private String adminPassword;

    public AdminAccountInitializer(
            EmployeeRepository employees,
            PasswordEncoder encoder) {
        this.employees = employees;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {

        if (adminName.isBlank()
                || adminEmail.isBlank()
                || adminPassword.isBlank()) {
            System.out.println("Admin setup skipped: credentials not configured.");
            return;
        }

        if (employees.existsByEmail(adminEmail)) {
            System.out.println("Admin account email already exists.");
            return;
        }

        Employee admin = new Employee();
        admin.setName(adminName);
        admin.setEmail(adminEmail);
        admin.setPassword(encoder.encode(adminPassword));
        admin.setRole(Role.ADMIN);

        employees.save(admin);

        System.out.println("Admin account created successfully.");
    }
}
