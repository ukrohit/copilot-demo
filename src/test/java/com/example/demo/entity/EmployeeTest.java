package com.example.demo.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {
    @Test
    void testEmployeeGettersAndSetters() {
        Employee emp = new Employee();
        emp.setId(1L);
        emp.setName("John Doe");
        emp.setEmail("john@example.com");
        emp.setDepartment("IT");
        assertEquals(1L, emp.getId());
        assertEquals("John Doe", emp.getName());
        assertEquals("john@example.com", emp.getEmail());
        assertEquals("IT", emp.getDepartment());
    }
}
