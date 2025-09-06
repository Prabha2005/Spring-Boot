package com.cognizant.ormlearn.service;

import com.cognizant.ormlearn.model.Employee;
import com.cognizant.ormlearn.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> getAllPermanentEmployees() {
        return employeeRepository.getAllPermanentEmployees();
    }
    public Employee get(int id) {
        return employeeRepository.findById(id).orElseThrow();
    }
    public void save(Employee employee) {
        employeeRepository.save(employee);
    }
 // hands-on 4
    public List<Object[]> getAverageSalaryByDepartment() {
        return employeeRepository.getAverageSalaryByDepartment();
    }
    
    // docx 3 hands-on 5

    public List<Employee> getAllEmployeesNative() {
        return employeeRepository.getAllEmployeesNative();
    }
    // hands-on 6

        @PersistenceContext
        private EntityManager entityManager;

        public List<Employee> getEmployeesByCriteria(String name, Integer departmentId, Boolean permanent) {

            CriteriaBuilder cb = entityManager.getCriteriaBuilder();
            CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
            
            Root<Employee> employee = cq.from(Employee.class);
            
            
            List<Predicate> predicates = new ArrayList<>();

            if (name != null && !name.isEmpty()) {
                predicates.add(cb.like(employee.get("name"), "%" + name + "%"));
            }

            if (departmentId != null) {
                predicates.add(cb.equal(employee.get("department").get("id"), departmentId));
            }

            if (permanent != null) {
                predicates.add(cb.equal(employee.get("permanent"), permanent));
            }

            // predicates
            cq.where(predicates.toArray(new Predicate[0]));

            // query
            return entityManager.createQuery(cq).getResultList();
        }
    }




