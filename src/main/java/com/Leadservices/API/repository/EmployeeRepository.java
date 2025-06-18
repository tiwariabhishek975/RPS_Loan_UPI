package com.Leadservices.API.repository;

import com.Leadservices.API.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findByContactNumber(String contactNumber);
    Optional<Employee> findByEmail(String email);
}