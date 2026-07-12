package com.comviva.ems.service.impl;

import com.comviva.ems.dto.EmployeeRequest;
import com.comviva.ems.dto.EmployeeResponse;
import com.comviva.ems.entity.Employee;
import com.comviva.ems.exception.DuplicateResourceException;
import com.comviva.ems.exception.ResourceNotFoundException;
import com.comviva.ems.mapper.EmployeeMapper;
import com.comviva.ems.repository.EmployeeRepository;
import com.comviva.ems.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    private final EmployeeMapper mapper;

    @Override
    public EmployeeResponse createEmployee(EmployeeRequest request) {

        log.info("Creating employee with employeeCode={}", request.employeeCode());

        validateDuplicateEmployee(request);

        Employee employee = mapper.toEntity(request);

        Employee savedEmployee = repository.save(employee);

        log.info("Employee created successfully. id={}", savedEmployee.getId());

        return mapper.toResponse(savedEmployee);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeResponse getEmployeeById(Long id) {

        log.debug("Fetching employee id={}", id);

        Employee employee = findEmployee(id);

        return mapper.toResponse(employee);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EmployeeResponse> getAllEmployees(Pageable pageable) {

        log.debug("Fetching employees page={} size={}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        return repository.findAll(pageable)
                .map(mapper::toResponse);
    }

    @Override
    public EmployeeResponse updateEmployee(Long id,
                                           EmployeeRequest request) {

        log.info("Updating employee id={}", id);

        Employee employee = findEmployee(id);

        validateUpdate(employee, request);

        employee.setEmployeeCode(request.employeeCode());
        employee.setFirstName(request.firstName());
        employee.setLastName(request.lastName());
        employee.setEmail(request.email());
        employee.setPhone(request.phone());
        employee.setDepartment(request.department());
        employee.setDesignation(request.designation());
        employee.setSalary(request.salary());
        employee.setJoiningDate(request.joiningDate());
        employee.setStatus(request.status());

        Employee updatedEmployee = repository.save(employee);

        log.info("Employee updated successfully id={}", id);

        return mapper.toResponse(updatedEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {

        log.warn("Deleting employee id={}", id);

        Employee employee = findEmployee(id);

        repository.delete(employee);

        log.info("Employee deleted successfully id={}", id);
    }

    // ------------------------------------------------------------------
    // Private Helper Methods
    // ------------------------------------------------------------------

    private Employee findEmployee(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with id : " + id));
    }

    private void validateDuplicateEmployee(EmployeeRequest request) {

        if (repository.existsByEmployeeCode(request.employeeCode())) {

            throw new DuplicateResourceException(
                    "Employee Code already exists : "
                            + request.employeeCode());
        }

        if (repository.existsByEmail(request.email())) {

            throw new DuplicateResourceException(
                    "Email already exists : "
                            + request.email());
        }
    }

    private void validateUpdate(Employee employee,
                                EmployeeRequest request) {

        repository.findByEmployeeCode(request.employeeCode())
                .filter(e -> !e.getId().equals(employee.getId()))
                .ifPresent(e -> {
                    throw new DuplicateResourceException(
                            "Employee Code already exists");
                });

        repository.findByEmail(request.email())
                .filter(e -> !e.getId().equals(employee.getId()))
                .ifPresent(e -> {
                    throw new DuplicateResourceException(
                            "Email already exists");
                });
    }

}
