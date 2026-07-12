package com.comviva.ems.controller;


import com.comviva.ems.dto.EmployeeRequest;
import com.comviva.ems.dto.EmployeeResponse;
import com.comviva.ems.payload.ApiResponse;
import com.comviva.ems.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "Employee API",
        description = "Employee Management REST APIs"
)
@Slf4j
@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    /**
     * Create Employee
     */
    @Operation(
            summary = "Create Employee",
            description = "Creates a new employee."
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201",
                    description = "Employee Created"),

            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400",
                    description = "Validation Failed"),

            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409",
                    description = "Duplicate Employee")
    })

    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeResponse>> createEmployee(
            @Valid @RequestBody EmployeeRequest request) {
        log.info("Received request to create employee with employeeCode={}, email={}",
                request.employeeCode(),
                request.email());

        EmployeeResponse response = employeeService.createEmployee(request);
        log.info("Employee created successfully with id={}, employeeCode={}",
                response.id(),
                response.employeeCode());
        ApiResponse<EmployeeResponse> apiResponse =
                ApiResponse.<EmployeeResponse>builder()
                        .success(true)
                        .message("Employee created successfully")
                        .data(response)
                        .build();

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(apiResponse);
    }

    /**
     * Get Employee By Id
     */

    @Operation(
            summary = "Get Employee",
            description = "Retrieve employee by id."
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200",
                    description = "Employee Found"),

            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404",
                    description = "Employee Not Found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponse>> getEmployeeById(
            @PathVariable Long id) {
        log.info("Received request to fetch employee with id={}", id);
        EmployeeResponse response = employeeService.getEmployeeById(id);
        log.info("Employee fetched successfully with id={}", id);
        ApiResponse<EmployeeResponse> apiResponse =
                ApiResponse.<EmployeeResponse>builder()
                        .success(true)
                        .message("Employee fetched successfully")
                        .data(response)
                        .build();

        return ResponseEntity.ok(apiResponse);
    }

    /**
     * Get All Employees
     */

    @Operation(
            summary = "Get All Employees",
            description = "Returns paginated employees."
    )
    @GetMapping
    public ResponseEntity<ApiResponse<Page<EmployeeResponse>>> getAllEmployees(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "10") int size,

            @RequestParam(defaultValue = "id") String sortBy,

            @RequestParam(defaultValue = "asc") String direction) {

        // log.info("Received request to fetch employees page={}, size={}, sort={}, direction={}",
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<EmployeeResponse> employees =
                employeeService.getAllEmployees(pageable);
        log.info("Successfully fetched {} employees", employees.getNumberOfElements());
        ApiResponse<Page<EmployeeResponse>> response =
                ApiResponse.<Page<EmployeeResponse>>builder()
                        .success(true)
                        .message("Employees fetched successfully")
                        .data(employees)
                        .build();

        return ResponseEntity.ok(response);
    }

    /**
     * Update Employee
     */

    @Operation(
            summary = "Update Employee",
            description = "Update existing employee."
    )
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponse>> updateEmployee(

            @PathVariable Long id,

            @Valid @RequestBody EmployeeRequest request) {
        log.info("Received request to update employee id={}", id);
        EmployeeResponse response =
                employeeService.updateEmployee(id, request);
        log.info("Employee updated successfully id={}", id);
        ApiResponse<EmployeeResponse> apiResponse =
                ApiResponse.<EmployeeResponse>builder()
                        .success(true)
                        .message("Employee updated successfully")
                        .data(response)
                        .build();

        return ResponseEntity.ok(apiResponse);
    }

    /**
     * Delete Employee
     */

    @Operation(
            summary = "Delete Employee",
            description = "Delete employee by id."
    )

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteEmployee(
            @PathVariable Long id) {
        log.info("Received request to delete employee id={}", id);
        employeeService.deleteEmployee(id);
        log.info("Employee deleted successfully id={}", id);
        ApiResponse<Void> response =
                ApiResponse.<Void>builder()
                        .success(true)
                        .message("Employee deleted successfully")
                        .data(null)
                        .build();

        return ResponseEntity.ok(response);
    }
}
