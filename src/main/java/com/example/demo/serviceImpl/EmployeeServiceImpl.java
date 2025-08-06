package com.example.demo.serviceImpl;

import com.example.demo.dto.EmployeePojo;
import com.example.demo.entity.Employee;
import com.example.demo.entity.EmployeeMapper;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.interfaces.NotificationService;
import com.example.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    @Qualifier("emailNotificationService")
    private NotificationService emailNotificationService;

    @Autowired
    @Qualifier("smsNotificationService")
    private NotificationService smsNotificationService;

    @Override
    public List<EmployeePojo> getAllEmployees() {
        return employeeRepository.findAll().stream()
            .map(EmployeeMapper::toPojo)
            .toList();
    }

    @Override
    public Optional<EmployeePojo> getEmployeeById(Long id) {
        return employeeRepository.findById(id)
            .map(EmployeeMapper::toPojo);
    }

    @Override
    public EmployeePojo createEmployee(EmployeePojo pojo) {
        Employee entity = EmployeeMapper.toEntity(pojo);
        Employee saved = employeeRepository.save(entity);
        // Send email notification
        emailNotificationService.send(saved.email(), "Employee Created", saved.name());
        // Send SMS notification
        smsNotificationService.send(saved.mobileNumber(), "Employee Created", saved.name());
        return EmployeeMapper.toPojo(saved);
    }

    @Override
    public Page<EmployeePojo> searchEmployees(String name, String department, String email, Pageable pageable) {
        return employeeRepository.findByFilters(name, department, email, pageable)
            .map(EmployeeMapper::toPojo);
    }

    @Override
    public EmployeePojo updateEmployee(Long id, EmployeePojo pojoDetails) {
        return employeeRepository.findById(id).map(employee -> {
            Employee updated = new Employee(
                employee.id(),
                pojoDetails.getName(),
                pojoDetails.getEmail(),
                pojoDetails.getDepartment(),
                pojoDetails.getMobileNumber()
            );
            Employee saved = employeeRepository.save(updated);
            emailNotificationService.send(saved.email(), "Employee Updated", saved.name());
            smsNotificationService.send(saved.mobileNumber(), "Employee Updated", saved.name());
            return EmployeeMapper.toPojo(saved);
        }).orElse(null);
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}
