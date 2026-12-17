package com.example.basics_one.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class student_controller {

    @GetMapping("/list")
    public String getstudent(){
        return "student name";
    }

    @PostMapping("/add")
    public String add(){
        return "added";
    }

    @DeleteMapping("/delete")
    public String del(){
        return "deleted";
    }

    @PutMapping("/updated")
    public String updated(){
        return "updated";
    }


}

