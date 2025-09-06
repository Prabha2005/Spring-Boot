package com.employee.EmployeeData.dao;

import com.employee.EmployeeData.model.Department;
import java.util.List;

public class DepartmentDao {
    private List<Department> departmentList;

    public DepartmentDao(List<Department> departmentList) {
        this.departmentList = departmentList;
    }

    public List<Department> getAllDepartments() {
        return departmentList;
    }
}
