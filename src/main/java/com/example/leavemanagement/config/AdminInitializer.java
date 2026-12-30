
package com.example.leavemanagement.config;

import com.example.leavemanagement.entity.Employee;
import com.example.leavemanagement.entity.Role;
import com.example.leavemanagement.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AdminInitializer implements ApplicationRunner {

    private static final Logger log =
            LoggerFactory.getLogger(AdminInitializer.class);

    private final EmployeeRepository employees;
    private final PasswordEncoder encoder;
    private final String email;
    private final String password;

    public AdminInitializer(
            EmployeeRepository employees,
            PasswordEncoder encoder,
            @Value("${ADMIN_EMAIL:}") String email,
            @Value("${ADMIN_PASSWORD:}") String password) {

        this.employees = employees;
        this.encoder = encoder;
        this.email = email;
        this.password = password;
    }

    @Override
    public void run(ApplicationArguments args) {

        if (email.isBlank() || password.isBlank()) {
            log.warn("No admin created: set ADMIN_EMAIL and ADMIN_PASSWORD");
            return;
        }

        var existing = employees.findByEmail(email);

        if (existing.isPresent()) {
            if (existing.get().getRole() != Role.ADMIN) {
                log.warn("Admin email already belongs to an employee");
            }
            return;
        }

        Employee admin = new Employee();
        admin.setName("Admin");
        admin.setEmail(email);
        admin.setPassword(encoder.encode(password));
        admin.setRole(Role.ADMIN);

        employees.save(admin);

        log.info("Admin account created successfully");
    }
}
