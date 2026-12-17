package com.example.basics_one.controller;

import com.example.basics_one.entity.people_entity;
import com.example.basics_one.entity.student_entity;
import com.example.basics_one.repository.people_repository;
import com.example.basics_one.repository.student_repository;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/basic")
@AllArgsConstructor // dependancy injection
public class student_controller_basic_one {

    public final student_repository st_repo;
    public final people_repository peo_repo;

    @GetMapping("/lists")
    public List<student_entity> get_students(){
        return st_repo.findAll();
    }

    @GetMapping("/ids")
    public student_entity get_by_id(){
        Optional<student_entity> students=st_repo.findById(1); // find by id ekedi optional use karanna one
        // mokada value eka null unoth error ekak enwa
        if(students.isPresent()){
            return students.get();
        }else{
            return new student_entity();
        }
    }

    @GetMapping("/name")
    public people_entity get_by_name(){
        Optional<people_entity> peo=peo_repo.findByName("sihara"); //optional is a data type
        if(peo.isPresent()){
            return peo.get();
        }else{
            return new people_entity();
        }
    }


}
