
package com.example.basics_one.repository;

import com.example.basics_one.entity.student_entity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface student_repository
        extends JpaRepository<student_entity, Integer> {
    //student_entity = enetity class eke nama

}
