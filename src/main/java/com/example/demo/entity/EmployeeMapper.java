package com.example.demo.entity;

import com.example.demo.dto.EmployeePojo;

public class EmployeeMapper {
    public static EmployeePojo toPojo(Employee entity) {
        if (entity == null) return null;
        return new EmployeePojo(entity.id(), entity.name(), entity.email(), entity.department(), entity.mobileNumber());
    }

    public static Employee toEntity(EmployeePojo pojo) {
        if (pojo == null) return null;
        return new Employee(pojo.getId(), pojo.getName(), pojo.getEmail(), pojo.getDepartment(), pojo.getMobileNumber());
    }
}
