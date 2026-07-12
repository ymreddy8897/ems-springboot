package com.comviva.ems.mapper;

import com.comviva.ems.dto.EmployeeRequest;
import com.comviva.ems.dto.EmployeeResponse;
import com.comviva.ems.entity.Employee;
import org.springframework.stereotype.Service;

@Service
public class EmployeeMapperImpl implements EmployeeMapper{
    @Override
    public Employee toEntity(EmployeeRequest request) {

        if (request == null) {
            return null;
        }

        Employee employee = new Employee();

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

        return employee;
    }

    @Override
    public EmployeeResponse toResponse(Employee employee) {

        if (employee == null) {
            return null;
        }

        return new EmployeeResponse(
                employee.getId(),
                employee.getEmployeeCode(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getPhone(),
                employee.getDepartment(),
                employee.getDesignation(),
                employee.getSalary(),
                employee.getJoiningDate(),
                employee.getStatus(),
                employee.getCreatedAt(),
                employee.getUpdatedAt()
        );
    }

    @Override
    public void updateEmployee(EmployeeRequest request,
                               Employee employee) {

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
    }

}
