package com.udacity.jdnd.course3.critter.user;

import jakarta.persistence.*;

import java.io.Serializable;
import java.time.DayOfWeek;
import java.util.Set;

@Entity
public class Employee implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    @ElementCollection
    private Set<EmployeeSkill> skills;

    @ElementCollection
    private Set<DayOfWeek> availDay;

    public Employee() {
    }

    public Employee(String name, Set<EmployeeSkill> skills, Set<DayOfWeek> availDay) {
        this.name = name;
        this.skills = skills;
        this.availDay = availDay;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<EmployeeSkill> getSkills() {
        return skills;
    }

    public void setSkills(Set<EmployeeSkill> skills) {
        this.skills = skills;
    }

    public Set<DayOfWeek> getAvailDay() {
        return availDay;
    }

    public void setAvailDay(Set<DayOfWeek> availDay) {
        this.availDay = availDay;
    }
}
