package com.example.springdemo.repository;

import com.example.springdemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // كل عمليات CRUD جاهزة تلقائياً
}