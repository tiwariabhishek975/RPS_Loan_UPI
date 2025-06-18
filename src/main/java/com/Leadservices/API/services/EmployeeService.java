package com.Leadservices.API.services;

import com.Leadservices.API.dto.EmployeeDto;
import com.Leadservices.API.entity.Employee;
import com.Leadservices.API.entity.Partner;
import com.Leadservices.API.exceptions.ResourceNotFoundException;
import com.Leadservices.API.exceptions.ValidationException;
import com.Leadservices.API.repository.EmployeeRepository;
import com.Leadservices.API.repository.PartnerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final PartnerRepository partnerRepository;

    @Transactional
    public Employee createEmployee(EmployeeDto dto) {
        Partner partner = partnerRepository.findById(dto.getPartnerId())
            .orElseThrow(() -> 
                new ResourceNotFoundException("Partner not found with id: " + dto.getPartnerId())
            );

        if (employeeRepository.findByContactNumber(dto.getContactNumber()).isPresent()) {
            throw new ValidationException("Contact number already exists");
        }

        if (employeeRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new ValidationException("Email already exists");
        }

        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setContactNumber(dto.getContactNumber());
        employee.setEmail(dto.getEmail());
        employee.setPartner(partner);
        
        return employeeRepository.save(employee);
    }

    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
    }
}