package com.example.demo.service;

import com.example.demo.dto.EmployeePojo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    List<EmployeePojo> getAllEmployees();
    Optional<EmployeePojo> getEmployeeById(Long id);
    EmployeePojo createEmployee(EmployeePojo employeePojo);
    Page<EmployeePojo> searchEmployees(String name, String department, String email, Pageable pageable);
    EmployeePojo updateEmployee(Long id, EmployeePojo employeePojo);
    void deleteEmployee(Long id);
}
