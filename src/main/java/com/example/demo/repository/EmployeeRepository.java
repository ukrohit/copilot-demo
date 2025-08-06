package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.example.demo.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    @Query("SELECT e FROM Employee e " +
           "WHERE (:name IS NULL OR e.name LIKE %:name%) " +
           "AND (:department IS NULL OR e.department = :department) " +
           "AND (:email IS NULL OR e.email LIKE %:email%)")
    Page<Employee> findByFilters(@Param("name") String name,
                                 @Param("department") String department,
                                 @Param("email") String email,
                                 Pageable pageable);
}
