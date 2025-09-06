package com.employee.sample.repository;

import com.employee.sample.Projection;
import com.employee.sample.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import com.employee.sample.Projection;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findByName(String name); // Find by name

    List<Employee> findByNameContaining(String keyword); // Partial match

    List<Employee> findByDepartmentId(Long departmentId); // Employees department
    List<Projection> findByDepartment_Name(String departmentName);
}
