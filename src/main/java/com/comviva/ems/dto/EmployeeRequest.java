package com.comviva.ems.dto;

import com.comviva.ems.enums.Department;
import com.comviva.ems.enums.Designation;
import com.comviva.ems.enums.EmployeeStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "Employee Request DTO")
public record EmployeeRequest(
        @Schema(
                description = "Employee Code",
                example = "EMP1001")
        @NotBlank(message = "Employee Code is required")
        String employeeCode,
        @Schema(
                description = "First Name",
                example = "John")
        @NotBlank(message = "First Name is required")
        @Size(max = 50)
        String firstName,
        @Schema(
                description = "Last Name",
                example = "Doe")
        @NotBlank(message = "Last Name is required")
        @Size(max = 50)
        String lastName,
        @Schema(
                description = "Email Address",
                example = "john@company.com")
        @Email(message = "Invalid email")
        @NotBlank
        String email,
        @Schema(
                description = "Phone Number",
                example = "9876543210")
        @Pattern(regexp = "^[0-9]{10}$", message = "Phone must contain 10 digits")
        String phone,

        @NotNull
        Department department,

        @NotNull
        Designation designation,

        @Positive
        BigDecimal salary,

        @NotNull
        LocalDate joiningDate,

        @NotNull
        EmployeeStatus status

) {


}
