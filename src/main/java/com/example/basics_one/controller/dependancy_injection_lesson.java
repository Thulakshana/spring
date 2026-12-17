package com.example.basics_one.controller;

import com.example.basics_one.repository.student_repository;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class dependancy_injection_lesson {

    private final student_repository st_repo; // this is a reference veariable

    public dependancy_injection_lesson(student_repository st_repo){ // that is constructor injection
        this.st_repo=st_repo;
    }

}
