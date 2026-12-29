package com.example.leavemanagement;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Uses a real server because MockMvc skips the error dispatch.
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class RegistrationErrorTest {

    @Autowired
    private TestRestTemplate http;

    @Test
    void publicRegistrationReportsTheRealError() {
        var valid = Map.of("name", "Dup", "email", "dup@example.com", "password", "secret123");
        var invalid = Map.of("name", "", "email", "bad", "password", "1");

        assertEquals(HttpStatus.OK, register(valid));
        assertEquals(HttpStatus.CONFLICT, register(valid));
        assertEquals(HttpStatus.BAD_REQUEST, register(invalid));
    }

    private Object register(Map<String, String> body) {
        return http.postForEntity("/api/employees/register", body, String.class).getStatusCode();
    }
}
