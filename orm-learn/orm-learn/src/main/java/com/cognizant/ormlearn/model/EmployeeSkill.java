package com.cognizant.ormlearn.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "employee_skill_map")
public class EmployeeSkill {

    @EmbeddedId
    private EmployeeSkillId id = new EmployeeSkillId();

    @ManyToOne
    @MapsId("employeeId")
    @JoinColumn(name = "es_em_id")
    private Employee employee;

    @ManyToOne
    @MapsId("skillId")
    @JoinColumn(name = "es_sk_id")
    private Skill skill;

    private int proficiency;
    private LocalDate endorsedOn;


    public EmployeeSkillId getId() { return id; }
    public void setId(EmployeeSkillId id) { this.id = id; }

    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) {
        this.employee = employee;
        this.id.setEmployeeId(employee.getId());
    }

    public Skill getSkill() { return skill; }
    public void setSkill(Skill skill) {
        this.skill = skill;
        this.id.setSkillId(skill.getId());
    }

    public int getProficiency() { return proficiency; }
    public void setProficiency(int proficiency) { this.proficiency = proficiency; }

    public LocalDate getEndorsedOn() { return endorsedOn; }
    public void setEndorsedOn(LocalDate endorsedOn) { this.endorsedOn = endorsedOn; }
}

