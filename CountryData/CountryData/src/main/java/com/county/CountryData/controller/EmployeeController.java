package com.county.CountryData.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.county.CountryData.model.Employee;
import com.county.CountryData.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private EmployeeService employeeService = new EmployeeService();

    @PutMapping
    public void updateEmployee(@RequestBody @Valid Employee employee) {
        employeeService.updateEmployee(employee);
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }
    
    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable int id) {
        employeeService.deleteEmployee(id);
    }

}
