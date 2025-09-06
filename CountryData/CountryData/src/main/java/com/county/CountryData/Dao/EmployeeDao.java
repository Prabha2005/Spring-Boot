package com.county.CountryData.Dao;
import java.util.*;

import com.county.CountryData.exception.EmployeeNotFoundException;
import com.county.CountryData.model.Department;
import com.county.CountryData.model.Employee;
import com.county.CountryData.model.Skill;

public class EmployeeDao {
    private static List<Employee> EMPLOYEE_LIST = new ArrayList<>();

    static {
        // Preload 1 employee
        Department dept = new Department();
        dept.setId(1);
        dept.setName("HR");

        Skill skill = new Skill();
        skill.setId(1);
        skill.setName("Communication");

        Employee e = new Employee();
        e.setId(1);
        e.setName("John");
        e.setSalary(5000.0);
        e.setPermanent(true);
        e.setDateOfBirth(new Date());
        e.setDepartment(dept);
        e.setSkills(List.of(skill));

        EMPLOYEE_LIST.add(e);
    }

    public void updateEmployee(Employee employee) throws EmployeeNotFoundException {
        boolean found = false;
        for (int i = 0; i < EMPLOYEE_LIST.size(); i++) {
            if (EMPLOYEE_LIST.get(i).getId() == employee.getId()) {
                EMPLOYEE_LIST.set(i, employee);
                found = true;
                break;
            }
        }
        if (!found) throw new EmployeeNotFoundException("Employee not found with id: " + employee.getId());
    }

    public List<Employee> getAll() {
        return EMPLOYEE_LIST;
    }
    
    public void deleteEmployee(int id) throws EmployeeNotFoundException {
        boolean removed = EMPLOYEE_LIST.removeIf(emp -> emp.getId() == id);
        if (!removed) {
            throw new EmployeeNotFoundException("Employee not found with id: " + id);
        }
    }

}
