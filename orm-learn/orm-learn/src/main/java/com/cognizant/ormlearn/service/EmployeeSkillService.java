package com.cognizant.ormlearn.service;

import com.cognizant.ormlearn.model.*;
import com.cognizant.ormlearn.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class EmployeeSkillService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private SkillRepository skillRepository;

    @Autowired
    private EmployeeSkillRepository employeeSkillRepository;
    
    @Transactional
    public void assignSkillWithProficiency(int empId, int skillId, int proficiency) {
        Employee employee = employeeRepository.findById(empId).orElseThrow();
        Skill skill = skillRepository.findById(skillId).orElseThrow();

        EmployeeSkill es = new EmployeeSkill();
        es.setEmployee(employee);
        es.setSkill(skill);
        es.setProficiency(proficiency);
        es.setEndorsedOn(LocalDate.now());

        employeeSkillRepository.save(es);
    }
    public List<EmployeeSkill> getSkillsForEmployee(int empId) {
        return employeeSkillRepository.findByEmployeeId(empId);
    }

    

}
