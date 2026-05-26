package com.example.springdemo.controller;

import com.example.springdemo.entity.Student;
import com.example.springdemo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    // READ ALL
    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // READ ONE
    @GetMapping("/{id}")
    public Optional<Student> getStudentById(@PathVariable Long id) {
        return studentRepository.findById(id);
    }

    // CREATE
    @GetMapping("/add")
    public Student addStudent() {
        Student s = new Student();
        s.setName("Sara");
        s.setMajor("CS");
        s.setGrade("A");
        return studentRepository.save(s);
    }

    // UPDATE
    @GetMapping("/update/{id}")
    public Student updateStudent(@PathVariable Long id) {
        Student s = studentRepository.findById(id).orElseThrow();
        s.setGrade("A+");
        return studentRepository.save(s);
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentRepository.deleteById(id);
        return "Student " + id + " deleted!";
    }
}