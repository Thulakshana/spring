package com.example.basics_one.repository;

import com.example.basics_one.entity.crud_entity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface crud_repository extends JpaRepository<crud_entity,Integer> {
}
