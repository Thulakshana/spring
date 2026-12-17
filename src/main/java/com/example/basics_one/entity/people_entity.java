package com.example.basics_one.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

//@Gettet + @Setter =@Data

public class people_entity {
    @Id
    private Integer id;
    private String name;
    private String address;



}
