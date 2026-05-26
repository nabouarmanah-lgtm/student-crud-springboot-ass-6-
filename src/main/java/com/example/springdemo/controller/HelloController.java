package com.example.springdemo.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        return "<h1>Welcome to Student Management System!</h1>";
    }
}