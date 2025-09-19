package com.test.student.student.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/student/hello")

public class Student {
    @GetMapping
    public String sayHello() {
        return "Hello, Student!";  // Response body
    }
}
