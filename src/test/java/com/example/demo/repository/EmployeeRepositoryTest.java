package com.example.demo.repository;

import com.example.demo.entity.Employee;
import com.example.demo.entity.EmployeeMapper;
import com.example.demo.dto.EmployeePojo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class EmployeeRepositoryTest {
    @Autowired
    private EmployeeRepository employeeRepository;

    @BeforeEach
    void setUp() {
        employeeRepository.deleteAll();
        employeeRepository.save(EmployeeMapper.toEntity(new EmployeePojo(null, "Alice", "alice@example.com", "HR")));
        employeeRepository.save(EmployeeMapper.toEntity(new EmployeePojo(null, "Bob", "bob@example.com", "IT")));
        employeeRepository.save(EmployeeMapper.toEntity(new EmployeePojo(null, "Charlie", "charlie@example.com", "IT")));
    }

    @Test
    void testSaveAndFindEmployee() {
        // Test saving a new employee and retrieving it from the repository
        EmployeePojo pojo = new EmployeePojo(null, "Jane Doe", "jane@example.com", "HR");
        Employee emp = EmployeeMapper.toEntity(pojo);
        employeeRepository.save(emp);
        List<Employee> employees = employeeRepository.findAll();
        // Assert that the employee list is not empty and the saved employee's name matches
        assertFalse(employees.isEmpty());
        EmployeePojo foundPojo = EmployeeMapper.toPojo(employees.get(0));
        assertEquals("Jane Doe", foundPojo.getName());
    }

    @Test
    void testFindByFilters_NameFilter() {
        // Test filtering employees by name using the findByFilters method
        Pageable pageable = PageRequest.of(0, 10);
        Page<Employee> page = employeeRepository.findByFilters("Bob", null, null, pageable);
        // Assert that one employee named "Bob" is returned
        assertEquals(1, page.getTotalElements());
        EmployeePojo foundPojo = EmployeeMapper.toPojo(page.getContent().get(0));
        assertEquals("Bob", foundPojo.getName());
    }

    @Test
    void testFindByFilters_DepartmentFilter() {
        // Test filtering employees by department using the findByFilters method
        Pageable pageable = PageRequest.of(0, 10);
        Page<Employee> page = employeeRepository.findByFilters(null, "IT", null, pageable);
        // Assert that two employees in the "IT" department are returned
        assertEquals(2, page.getTotalElements());
    }

    @Test
    void testFindByFilters_EmailFilter() {
        // Test filtering employees by email using the findByFilters method
        Pageable pageable = PageRequest.of(0, 10);
        Page<Employee> page = employeeRepository.findByFilters(null, null, "alice@example.com", pageable);
        // Assert that one employee with the email "alice@example.com" is returned
        assertEquals(1, page.getTotalElements());
        EmployeePojo foundPojo = EmployeeMapper.toPojo(page.getContent().get(0));
        assertEquals("Alice", foundPojo.getName());
    }

    @Test
    void testFindByFilters_AllNull() {
        // Test retrieving all employees when all filter parameters are null
        Pageable pageable = PageRequest.of(0, 10);
        Page<Employee> page = employeeRepository.findByFilters(null, null, null, pageable);
        // Assert that all three employees are returned
        assertEquals(3, page.getTotalElements());
    }
}

