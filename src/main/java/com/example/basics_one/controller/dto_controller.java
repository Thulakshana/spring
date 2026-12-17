package com.example.basics_one.controller;

import com.example.basics_one.dto.dto_file;
import com.example.basics_one.entity.dto_entity;
import com.example.basics_one.services.dto_service;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/dto")
@AllArgsConstructor
public class dto_controller {

    private dto_service dt_serv;

    @GetMapping("/first/{id}")
    //responseEntity= apita eliyata denna one data type eka denwa mehema (dto file eka)
    public ResponseEntity<dto_file> get_dto(@PathVariable Integer id){
        // we can use assign data =@pathvariable , @Requesetparam
       return dt_serv.getDto(id);

    }


}
