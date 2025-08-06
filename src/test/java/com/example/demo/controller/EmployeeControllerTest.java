package com.example.demo.controller;

import com.example.demo.dto.EmployeePojo;
import com.example.demo.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;
import java.util.Optional;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeControllerTest {
    @Mock
    EmployeeService employeeService;

    @InjectMocks
    EmployeeController employeeController;

    public EmployeeControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllEmployees() {
        when(employeeService.getAllEmployees()).thenReturn(Collections.emptyList());
        List<EmployeePojo> result = employeeController.getAllEmployees();
        assertTrue(result.isEmpty());
    }

    @Test
    void testGetEmployeeById() {
        EmployeePojo emp = new EmployeePojo(1L, "John Doe", "john@example.com", "IT");
        when(employeeService.getEmployeeById(1L)).thenReturn(Optional.of(emp));
        ResponseEntity<EmployeePojo> response = employeeController.getEmployeeById(1L);
        assertEquals(200, response.getStatusCode().value());
        assertEquals(emp, response.getBody());
    }
}
