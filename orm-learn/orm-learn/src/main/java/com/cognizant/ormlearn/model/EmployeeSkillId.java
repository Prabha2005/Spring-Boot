package com.cognizant.ormlearn.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@SuppressWarnings("serial")
@Embeddable
public class EmployeeSkillId implements Serializable {

    private int employeeId;
    private int skillId;

    public EmployeeSkillId() {}

    public EmployeeSkillId(int employeeId, int skillId) {
        this.employeeId = employeeId;
        this.skillId = skillId;
    }


    public int getEmployeeId() { return employeeId; }
    public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }

    public int getSkillId() { return skillId; }
    public void setSkillId(int skillId) { this.skillId = skillId; }

    // hashCode equals

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EmployeeSkillId)) return false;
        EmployeeSkillId that = (EmployeeSkillId) o;
        return employeeId == that.employeeId && skillId == that.skillId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId, skillId);
    }
}
