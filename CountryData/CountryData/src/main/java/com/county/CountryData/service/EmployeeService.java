package com.county.CountryData.service;

import java.util.List;

import com.county.CountryData.Dao.EmployeeDao;
import com.county.CountryData.model.Employee;

public class EmployeeService {

    private EmployeeDao employeeDao = new EmployeeDao();

    public void updateEmployee(Employee employee) {
        employeeDao.updateEmployee(employee);
    }

    public List<Employee> getAllEmployees() {
        return employeeDao.getAll();
    }
    
    public void deleteEmployee(int id) {
        employeeDao.deleteEmployee(id);
    }

}
