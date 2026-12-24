package com.coderworld.employees.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.coderworld.employees.dto.EmployeeRequest;
import com.coderworld.employees.dto.EmployeeResponse;
import com.coderworld.employees.exception.EmployeeNotFoundException;
import com.coderworld.employees.service.EmployeeService;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    MockMvc mvc;

    @MockitoBean
    EmployeeService service;

    String validJson = """
            {"firstName": "Asha", "lastName": "Rao", "email": "asha.rao@example.com",
             "department": "Engineering", "salary": 95000.00, "hireDate": "2023-03-15"}
            """;

    @Test
    void createReturns201WithLocation() throws Exception {
        when(service.create(any(EmployeeRequest.class))).thenReturn(new EmployeeResponse(1L,
                "Asha", "Rao", "asha.rao@example.com", "Engineering",
                new BigDecimal("95000.00"), LocalDate.of(2023, 3, 15)));

        mvc.perform(post("/api/employees").contentType(MediaType.APPLICATION_JSON).content(validJson))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/employees/1"))
                .andExpect(jsonPath("$.email").value("asha.rao@example.com"));
    }

    @Test
    void createWithBlankNameReturns400() throws Exception {
        String invalidJson = validJson.replace("\"Asha\"", "\"\"");

        mvc.perform(post("/api/employees").contentType(MediaType.APPLICATION_JSON).content(invalidJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.firstName").value("must not be blank"));
    }

    @Test
    void getMissingEmployeeReturns404() throws Exception {
        when(service.findById(99L)).thenThrow(new EmployeeNotFoundException(99L));

        mvc.perform(get("/api/employees/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail").value("Employee 99 was not found"));
    }
}
