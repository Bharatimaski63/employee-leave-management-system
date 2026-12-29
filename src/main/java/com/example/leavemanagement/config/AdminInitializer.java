package com.example.leavemanagement.config;

import com.example.leavemanagement.entity.Employee;
import com.example.leavemanagement.entity.Role;
import com.example.leavemanagement.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/** Creates the admin account at startup from ADMIN_EMAIL and ADMIN_PASSWORD. */
@Component
public class AdminInitializer implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(AdminInitializer.class);

    private final EmployeeRepository employees;
    private final PasswordEncoder encoder;
    private final String email;
    private final String password;

    public AdminInitializer(
            EmployeeRepository employees,
            PasswordEncoder encoder,
            @Value("${ADMIN_EMAIL:}") String email,
            @Value("${ADMIN_PASSWORD:}") String password,
            @Value("${spring.datasource.url}") String databaseUrl) {
        this.employees = employees;
        this.encoder = encoder;
        // The documented default login only applies to the throwaway in-memory
        // database, so a deployed app never gets a publicly known password.
        boolean local = databaseUrl.startsWith("jdbc:h2:mem:");
        this.email = email.isBlank() && local ? "admin@example.com" : email;
        this.password = password.isBlank() && local ? "ChangeThisAdmin123!" : password;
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
                log.warn("No admin created: ADMIN_EMAIL already belongs to an employee");
            }
            return;
        }

        Employee admin = new Employee();
        admin.setName("Admin");
        admin.setEmail(email);
        admin.setPassword(encoder.encode(password));
        admin.setRole(Role.ADMIN);
        employees.save(admin);
    }
}
