package com.ems.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name="projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String projectName;

    @ManyToMany(mappedBy="projects")
    private List<Employee> employees;

    public Project() {}

    public Project(String projectName) {
        this.projectName = projectName;
    }

    // Getters & setters
}
