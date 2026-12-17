package com.example.basics_one.services;

import com.example.basics_one.dto.dto_file;
import com.example.basics_one.entity.dto_entity;
import com.example.basics_one.repository.dto_repository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class dto_service {

    private final dto_repository dt_repo;

public ResponseEntity<dto_file>getDto(Integer id){

dto_file dt_obj=new dto_file();
    Optional<dto_entity>optionaldto=dt_repo.findById(id);
    if(optionaldto.isPresent()){
        dto_entity dt_en=optionaldto.get();
        dt_obj.setId(dt_en.getId());
        dt_obj.setName(dt_en.getName());
        dt_obj.setAddress(dt_en.getAddress());
        return ResponseEntity.ok(dt_obj);
    }else{
        return ResponseEntity.notFound().build();
    }

}
}
