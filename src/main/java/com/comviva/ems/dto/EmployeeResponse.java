package com.comviva.ems.dto;

import com.comviva.ems.enums.Department;
import com.comviva.ems.enums.Designation;
import com.comviva.ems.enums.EmployeeStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record EmployeeResponse(
        Long id,
        String employeeCode,
        String firstName,
        String lastName,
        String email,
        String phone,
        Department department,
        Designation designation,
        BigDecimal salary,
        LocalDate joiningDate,
        EmployeeStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
