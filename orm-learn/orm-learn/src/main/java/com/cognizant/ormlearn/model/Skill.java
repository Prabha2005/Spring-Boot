package com.cognizant.ormlearn.model;

import java.util.Set;

import jakarta.persistence.*;

@Entity
@Table(name = "skill")
public class Skill {

    @Id
    @Column(name = "sk_id")
    private int id;

    @Column(name = "sk_name")
    private String name;


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public String toString() {
        return "Skill [id=" + id + ", name=" + name + "]";
    }
    // docx hands-on 6
    @ManyToMany(mappedBy = "skillList", fetch = FetchType.EAGER)
    private Set<Employee> employeeList;

}
