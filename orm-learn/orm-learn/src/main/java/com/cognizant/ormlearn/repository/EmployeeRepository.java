package com.cognizant.ormlearn.repository;

import com.cognizant.ormlearn.model.Employee;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	@Query("SELECT e FROM Employee e LEFT JOIN FETCH e.department d LEFT JOIN FETCH e.skillList WHERE e.permanent = true")
	List<Employee> getAllPermanentEmployees();
	// hands-on 4
	@Query("SELECT e.department.name, AVG(e.salary) FROM Employee e GROUP BY e.department.name")
	List<Object[]> getAverageSalaryByDepartment();
	
	// docx 3 hands-on 5
	@Query(value = "SELECT * FROM employee", nativeQuery = true)
	List<Employee> getAllEmployeesNative();


}

