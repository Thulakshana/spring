package com.example.basics_one.repository;

import com.example.basics_one.entity.dto_entity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface dto_repository extends JpaRepository<dto_entity, Integer> {

}