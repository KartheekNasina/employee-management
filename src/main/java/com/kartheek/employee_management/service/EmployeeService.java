package com.kartheek.employee_management.service;

import com.kartheek.employee_management.dto.EmployeeRequestDto;
import com.kartheek.employee_management.dto.EmployeeResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface EmployeeService {

    EmployeeResponseDto createEmployee(EmployeeRequestDto employeeRequestDto);

    Page<EmployeeResponseDto> getAllEmployees(Pageable pageable);

    EmployeeResponseDto getEmployeeById(Long id);

    EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto employeeRequestDto);

    void deleteEmployee(Long id);
}