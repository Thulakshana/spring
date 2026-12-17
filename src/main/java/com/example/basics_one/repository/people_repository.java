package com.example.basics_one.repository;

import com.example.basics_one.entity.people_entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface people_repository extends JpaRepository<people_entity,Integer> {
    // custom sql quaries

    Optional<people_entity> findByName(String name); // id eken wenuwata name walin ganna custom query eka

    // @Query(value = "SELECT * FROM people WHERE id = ?1", nativeQuery = true);
    // me widihata native query liyannath puluwan




}
