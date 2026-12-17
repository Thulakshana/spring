package com.example.basics_one.controller;

import com.example.basics_one.dto.crud_dto;
import com.example.basics_one.dto.request.create_crud_dto;
import com.example.basics_one.entity.crud_entity;
import com.example.basics_one.services.crud_service;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/crud")
@AllArgsConstructor
public class crud_controler {

    private final crud_service cr_service;

    @GetMapping("/get/{id}")
    public ResponseEntity<crud_dto> get_user(@PathVariable Integer id){
        return cr_service.get_user(id);
    }

    @PostMapping("/add")
    public ResponseEntity<crud_entity> add_user(@RequestBody create_crud_dto craetedto){
        return cr_service.add_user(craetedto);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> delete_student(@RequestParam Integer id){
        return cr_service.delete_user(id);
    }

    @PostMapping("/update")
    public ResponseEntity<String> update_user(@RequestParam Integer id,@RequestParam String new_name){
        return cr_service.update_user(id,new_name);

    }





}
