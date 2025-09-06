package com.employee.sample.controller;

import com.employee.sample.model.Employee;
import com.employee.sample.repository.EmployeeRepository;
import com.employee.sample.service.EmployeeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @GetMapping("/sorted")
    public List<Employee> getAllEmployeesSorted() {
        Sort sort = Sort.by(Direction.ASC, "name"); // or DESC
        return employeeRepository.findAll(sort);
    }

    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeRepository.save(employee);
    }

    @GetMapping("/search")
    public List<Employee> searchByName(@RequestParam String name) {
        return employeeRepository.findByNameContaining(name);
    }

    @GetMapping("/page")
    public Page<Employee> getEmployeesWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id,asc") String[] sort) {

        String sortBy = sort[0];
        String direction = sort[1];

        Sort sortObj = Sort.by(Direction.fromString(direction), sortBy);
        Pageable pageable = PageRequest.of(page, size, sortObj);
        return employeeRepository.findAll(pageable);
    }

    @PostMapping("/batch")
    public ResponseEntity<String> saveBatch(@RequestBody List<Employee> employees) {
        employeeService.saveEmployeesInBatch(employees);
        return ResponseEntity.ok("Batch saved successfully!");
    }
}
