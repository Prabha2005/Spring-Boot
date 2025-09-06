package com.cognizant.ormlearn.repository;

import com.cognizant.ormlearn.model.EmployeeSkill;
import com.cognizant.ormlearn.model.EmployeeSkillId;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeSkillRepository extends JpaRepository<EmployeeSkill, EmployeeSkillId> {
	List<EmployeeSkill> findByEmployeeId(int employeeId);
	List<EmployeeSkill> findBySkillIdOrderByProficiencyDesc(int skillId);
}