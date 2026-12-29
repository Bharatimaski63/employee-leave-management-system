package com.example.leavemanagement;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ApiTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void adminCanReviewLeaveAndNoResponseContainsPasswords() throws Exception {
        mvc.perform(post("/api/employees/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Test\",\"email\":\"test@example.com\",\"password\":\"secret123\"}"))
            .andExpect(status().isOk())
            .andExpect(content().string(not(containsString("password"))));

        String day = LocalDate.now().plusDays(7).toString();
        mvc.perform(post("/api/leaves")
                .header(HttpHeaders.AUTHORIZATION, basic("test@example.com", "secret123"))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"startDate\":\"" + day + "\",\"endDate\":\"" + day + "\",\"reason\":\"Trip\"}"))
            .andExpect(status().isOk())
            .andExpect(content().string(not(containsString("password"))));

        mvc.perform(get("/api/admin/leaves")
                .header(HttpHeaders.AUTHORIZATION, basic("admin@example.com", "ChangeThisAdmin123!")))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].employee.email").value("test@example.com"))
            .andExpect(content().string(not(containsString("password"))));
    }

    private static String basic(String user, String password) {
        return "Basic " + java.util.Base64.getEncoder()
            .encodeToString((user + ":" + password).getBytes());
    }
}
