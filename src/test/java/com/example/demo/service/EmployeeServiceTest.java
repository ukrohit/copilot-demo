package com.example.demo.service;

import com.example.demo.dto.EmployeePojo;
import com.example.demo.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Optional;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeServiceTest {
    @Mock
    EmployeeRepository employeeRepository;

    @InjectMocks
    EmployeeServiceImpl employeeService;

    public EmployeeServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllEmployees() {
        when(employeeRepository.findAll()).thenReturn(Collections.emptyList());
        assertTrue(employeeService.getAllEmployees().isEmpty());
    }

    @Test
    void testCreateEmployee() {
        EmployeePojo emp = new EmployeePojo(1L, "John Doe", "john@example.com", "IT");
        when(employeeRepository.save(any())).thenReturn(new com.example.demo.entity.Employee(1L, "John Doe", "john@example.com", "IT"));
        assertEquals(emp, employeeService.createEmployee(emp));
    }

    @Test
    void testGetEmployeeById() {
        EmployeePojo emp = new EmployeePojo(1L, "John Doe", "john@example.com", "IT");
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(new com.example.demo.entity.Employee(1L, "John Doe", "john@example.com", "IT")));
        Optional<EmployeePojo> result = employeeService.getEmployeeById(1L);
        assertTrue(result.isPresent());
        assertEquals(emp, result.get());
    }
}
