package com.comviva.ems.repository;

import com.comviva.ems.entity.Employee;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
    /**
     * Find employee by employee code.
     *
     * @param employeeCode employee code
     * @return Optional<Employee>
     */
    Optional<Employee> findByEmployeeCode(String employeeCode);

    /**
     * Find employee by email.
     *
     * @param email employee email
     * @return Optional<Employee>
     */
    Optional<Employee> findByEmail(String email);

    /**
     * Check employee code exists.
     *
     * @param employeeCode employee code
     * @return true if exists
     */
    boolean existsByEmployeeCode(String employeeCode);

    /**
     * Check email exists.
     *
     * @param email employee email
     * @return true if exists
     */
    boolean existsByEmail(String email);

    /**
     * Delete employee by employee code.
     */
    void deleteByEmployeeCode(String employeeCode);

    /**
     * Search employees by first name.
     */
    Optional<Employee> findByFirstNameIgnoreCase(String firstName);
}
