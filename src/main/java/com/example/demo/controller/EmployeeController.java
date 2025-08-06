package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
import com.example.demo.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public List<com.example.demo.dto.EmployeePojo> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{id}")
    public ResponseEntity<com.example.demo.dto.EmployeePojo> getEmployeeById(@PathVariable Long id) {
        Optional<com.example.demo.dto.EmployeePojo> employee = employeeService.getEmployeeById(id);
        return employee.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public com.example.demo.dto.EmployeePojo createEmployee(@RequestBody com.example.demo.dto.EmployeePojo pojo) {
        return employeeService.createEmployee(pojo);
    }

    @GetMapping("/search")
    public org.springframework.data.domain.Page<com.example.demo.dto.EmployeePojo> searchEmployees(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String email,
            @org.springframework.data.web.PageableDefault(size = 10, sort = "name") org.springframework.data.domain.Pageable pageable) {
        return employeeService.searchEmployees(name, department, email, pageable);
    }

    @PutMapping("/{id}")
    public ResponseEntity<com.example.demo.dto.EmployeePojo> updateEmployee(@PathVariable Long id, @RequestBody com.example.demo.dto.EmployeePojo pojoDetails) {
        com.example.demo.dto.EmployeePojo updatedEmployee = employeeService.updateEmployee(id, pojoDetails);
        if (updatedEmployee != null) {
            return ResponseEntity.ok(updatedEmployee);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}
