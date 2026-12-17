package com.example.basics_one.services;

import com.example.basics_one.dto.crud_dto;
import com.example.basics_one.dto.request.create_crud_dto;
import com.example.basics_one.entity.crud_entity;
import com.example.basics_one.repository.crud_repository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Optional;

@Service
@AllArgsConstructor
public class crud_service {

    private final crud_repository cr_repo;


    public ResponseEntity<crud_dto>get_user(Integer id){
//entity type eke eka dto type ekata harawala userta denwa

        crud_dto crud_obj=new crud_dto();

        Optional<crud_entity> crudoptional=cr_repo.findById(id);

        if(crudoptional.isPresent()){

            crud_entity crud_en=crudoptional.get();

            crud_obj.setId(crud_en.getId());
            crud_obj.setName(crud_en.getName());
            crud_obj.setAddress(crud_en.getAddress());

            return ResponseEntity.ok(crud_obj);

        }else{
            return ResponseEntity.notFound().build();
        }

    }

    ////////////////////////////////////////////////////////////////////////

    public ResponseEntity<crud_entity> add_user(create_crud_dto createdto){
        // dto type eka entity type ejata harawala eken repository eka haraha database ekata input karanwa

      crud_entity cr_en=new crud_entity();
      cr_en.setUsername(createdto.getUsername());
      cr_en.setPassword(createdto.getPassword());

      cr_repo.save(cr_en);

      ResponseEntity<crud_entity> responseEntity=ResponseEntity.ok(cr_en);
      return responseEntity;

    }

    /////////////////////////////////////////////////////////////////////////////////

    public ResponseEntity<String> delete_user(Integer id){
        Optional<crud_entity> optionalCrudEntity=cr_repo.findById(id);
        if(optionalCrudEntity.isPresent()){
            cr_repo.deleteById(id);
            return ResponseEntity.ok("user deleted");
        }else{
            return ResponseEntity.notFound().build();
        }
    }

    /////////////////////////////////////////////////////////////////////////////////

    public ResponseEntity<String> update_user(Integer id,String new_name){
        Optional<crud_entity>optionalCrudEntity=cr_repo.findById(id);
        if(optionalCrudEntity.isPresent()){
            crud_entity crud=optionalCrudEntity.get();
            crud.setName(new_name);
            cr_repo.save(crud);
            return ResponseEntity.ok("user updated");

        }else{
            return ResponseEntity.notFound().build();
        }
    }


}
