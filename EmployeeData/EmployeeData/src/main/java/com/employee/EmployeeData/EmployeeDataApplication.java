package com.employee.EmployeeData;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ImportResource;

@SpringBootApplication(exclude = {
	    org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration.class,
	    org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration.class
	})
	@ImportResource("classpath:employee.xml")
	public class EmployeeDataApplication {
	    public static void main(String[] args) {
	        SpringApplication.run(EmployeeDataApplication.class, args);
	    }
	}

/*
package com.employee.EmployeeData;

import com.employee.EmployeeData.dao.EmployeeDao;
import com.employee.EmployeeData.model.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;

public class EmployeeDataApplication {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("employee.xml");
        EmployeeDao employeeDao = (EmployeeDao) context.getBean("employeeDao");
        List<Employee> employeeList = employeeDao.getAllEmployees();

        for (Employee emp : employeeList) {
            System.out.println("ID: " + emp.getId());
            System.out.println("Name: " + emp.getName());
            System.out.println("Department: " + emp.getDepartment().getName());
            System.out.println("-----------------------");
        }
    }
}

*/