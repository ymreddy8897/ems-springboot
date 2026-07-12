package com.comviva.ems.mapper;

import com.comviva.ems.dto.EmployeeRequest;
import com.comviva.ems.dto.EmployeeResponse;
import com.comviva.ems.entity.Employee;

public interface EmployeeMapper {

    Employee toEntity(EmployeeRequest request);

    EmployeeResponse toResponse(Employee employee);

    void updateEmployee(EmployeeRequest request,
                        Employee employee);


}
