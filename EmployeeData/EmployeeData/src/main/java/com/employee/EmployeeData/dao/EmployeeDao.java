package com.employee.EmployeeData.dao;


import com.employee.EmployeeData.model.Employee;
import java.util.List;

public class EmployeeDao {

    private List<Employee> employeeList;

    public EmployeeDao(List<Employee> employeeList) {
        this.employeeList = employeeList;
    }

    public List<Employee> getAllEmployees() {
        return employeeList;
    }
}
