package com.cognizant.ormlearn;

import com.cognizant.ormlearn.model.*;
import com.cognizant.ormlearn.repository.*;
import com.cognizant.ormlearn.service.*;
import com.cognizant.ormlearn.service.exception.CountryNotFoundException;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class OrmLearnApplication {

	private static final Logger LOGGER = LoggerFactory.getLogger(OrmLearnApplication.class);

	private static StockRepository stockRepository;
	private static CountryService countryService;
	private static EmployeeRepository employeeRepository;
	private static DepartmentRepository departmentRepository;
	private static EmployeeSkillService employeeSkillService;
	private static SkillService skillService;
	private static AttemptService attemptService;

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(OrmLearnApplication.class, args);

		// Initialize beans
		countryService = context.getBean(CountryService.class);
		skillService = context.getBean(SkillService.class);
		employeeService = context.getBean(EmployeeService.class);
		employeeRepository = context.getBean(EmployeeRepository.class);
		departmentRepository = context.getBean(DepartmentRepository.class);
		employeeSkillService = context.getBean(EmployeeSkillService.class);
		stockRepository = context.getBean(StockRepository.class);
		attemptService = context.getBean(AttemptService.class);

		// Test methods
		testAddCountry();
		testFindCountryByCode();
		testCountryService();
		testUpdateCountry();
		testDeleteCountry();
		testSearchCountries();
		testStockQueries();
		testGetEmployee();
		testGetDepartment();
		testAssignSkillWithProficiency();
		testGetAllPermanentEmployees();
		testGetAttemptDetails();
		testGetAverageSalaryByDepartment();
		
		// docx 3 hands-on 5
		testGetAllEmployeesNative();
		
		// hands-on 6
		testCriteriaQuery();


	}

	private static void testAddCountry() {
		LOGGER.info("Start");
		Country country = new Country();
		country.setCode("XY");
		country.setName("Xyland");
		countryService.addCountry(country);
		LOGGER.info("End");
	}

	private static void testFindCountryByCode() {
		LOGGER.info("Start");
		try {
			Country country = countryService.findCountryByCode("IN");
			LOGGER.debug("Country: {}", country);
		} catch (CountryNotFoundException e) {
			LOGGER.error("Exception: {}", e.getMessage());
		}
		LOGGER.info("End");
	}

	private static void testCountryService() {
		LOGGER.info("Start");
		try {
			Country newCountry = new Country();
			newCountry.setCode("AU");
			newCountry.setName("Australia");
			countryService.addCountry(newCountry);
			countryService.updateCountry("AU", "Australia Updated");
			Country country = countryService.findCountryByCode("AU");
			LOGGER.debug("Updated Country: {}", country);
			countryService.searchCountries("Uni").forEach(c -> LOGGER.debug("Match: {}", c));
			countryService.deleteCountry("AU");
		} catch (CountryNotFoundException e) {
			LOGGER.error("Error: ", e);
		}
		LOGGER.info("End");
	}

	private static void testUpdateCountry() {
		LOGGER.info("Start");
		try {
			countryService.updateCountry("XY", "Xyland Updated");
			Country updatedCountry = countryService.findCountryByCode("XY");
			LOGGER.debug("Updated Country: {}", updatedCountry);
		} catch (CountryNotFoundException e) {
			LOGGER.error("Country not found", e);
		}
		LOGGER.info("End");
	}

	private static void testDeleteCountry() {
		LOGGER.info("Start");
		countryService.deleteCountry("XY");
		try {
			countryService.findCountryByCode("XY");
		} catch (CountryNotFoundException e) {
			LOGGER.error("Confirmed deletion: {}", e.getMessage());
		}
		LOGGER.info("End");
	}

	private static void testSearchCountries() {
		LOGGER.info("Start");
		List<Country> result = countryService.searchCountries("ou");
		result.forEach(c -> LOGGER.debug("Contains ou: {}", c));
		List<Country> sortedResult = countryService.searchCountriesSorted("ou");
		sortedResult.forEach(c -> LOGGER.debug("Sorted: {}", c));
		List<Country> startsWithZ = countryService.searchCountriesStartingWith("Z");
		startsWithZ.forEach(c -> LOGGER.debug("StartsWith Z: {}", c));
		LOGGER.info("End");
	}

	private static void testStockQueries() {
		LOGGER.info("Start testStockQueries");
		Date start = Date.valueOf("2019-09-01");
		Date end = Date.valueOf("2019-09-30");
		stockRepository.findByCodeAndDateBetween("FB", start, end)
				.forEach(stock -> LOGGER.debug("FB Sept 2019: {}", stock));
		stockRepository.findByCodeAndCloseGreaterThan("GOOGL", new BigDecimal("1250"))
				.forEach(stock -> LOGGER.debug("GOOGL > 1250: {}", stock));
		stockRepository.findTop3ByOrderByVolumeDesc()
				.forEach(stock -> LOGGER.debug("Top Volume: {}", stock));
		stockRepository.findTop3ByCodeOrderByCloseAsc("NFLX")
				.forEach(stock -> LOGGER.debug("Lowest NFLX: {}", stock));
		LOGGER.info("End testStockQueries");
	}

	private static void testGetEmployee() {
		LOGGER.info("Start");
		Employee employee = employeeService.get(1);
		LOGGER.debug("Employee: {}", employee);
		Department dept = employee.getDepartment();
		LOGGER.debug("Department: {}", dept != null ? dept.getName() : "Not Assigned");
		LOGGER.info("End");
	}

	private static void testGetDepartment() {
		LOGGER.info("Start");
		Department department = departmentRepository.findById(1).get();
		LOGGER.debug("Department: {}", department);
		LOGGER.debug("Employees: {}", department.getEmployeeList());
		LOGGER.info("End");
	}

	private static void testAssignSkillWithProficiency() {
		LOGGER.info("Start");
		employeeSkillService.assignSkillWithProficiency(10, 2, 8);
		LOGGER.info("End");
	}

	private static void testGetAllPermanentEmployees() {
		LOGGER.info("Start");
		List<Employee> employees = employeeService.getAllPermanentEmployees();
		for (Employee e : employees) {
			LOGGER.debug("Employee: {}", e.getName());
			LOGGER.debug("Department: {}", e.getDepartment().getName());
			LOGGER.debug("Skills: {}", e.getSkillList().stream().map(Skill::getName).toList());
		}
		LOGGER.info("End");
	}

	private static void testGetAttemptDetails() {
		LOGGER.info("Start");
		Attempt attempt = attemptService.getAttempt(1, 2);

		for (AttemptQuestion aq : attempt.getAttemptQuestions()) {
			Question q = aq.getQuestion();
			LOGGER.info("Q: {}", q.getText());
			int count = 1;
			for (AttemptOption ao : aq.getAttemptOptions()) {
				Option o = ao.getOption();
				LOGGER.info("\t{}) {}\t{}\t{}", count++, o.getText(), o.getScore(), ao.isSelected());
			}
		}
		LOGGER.info("End");
	}

	private static void testGetAverageSalaryByDepartment() {
		LOGGER.info("Start");
		List<Object[]> result = employeeService.getAverageSalaryByDepartment();
		for (Object[] row : result) {
			String deptName = (String) row[0];
			Double avgSalary = (Double) row[1];
			LOGGER.info("Department: {} | Average Salary: {}", deptName, avgSalary);
		}
		LOGGER.info("End");
	}
	
	// docx 3 hands-on 5
	@Autowired
	private static EmployeeService employeeService;

	public static void testGetAllEmployeesNative() {
	    LOGGER.info("Start");
	    List<Employee> employees = employeeService.getAllEmployeesNative();
	    LOGGER.debug("All Employees using Native Query: {}", employees);
	    LOGGER.info("End");
	}
	// hands-on 6
	public static void testCriteriaQuery() {
	    LOGGER.info("Start");

	    // Eg: Filter employees with name 'John', departmentId = 2, permanent = true
	    List<Employee> employees = employeeService.getEmployeesByCriteria("John", 2, true);
	    
	    LOGGER.debug("Filtered Employees: {}", employees);
	    LOGGER.info("End");
	}

}
