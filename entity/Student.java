package com.example.springdemo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String major;
    private String grade;

    // Getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getMajor() { return major; }
    public String getGrade() { return grade; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setMajor(String major) { this.major = major; }
    public void setGrade(String grade) { this.grade = grade; }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name=" + name + 
               ", major=" + major + ", grade=" + grade + "}";
    }
}