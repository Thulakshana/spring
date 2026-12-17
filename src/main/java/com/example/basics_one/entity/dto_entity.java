package com.example.basics_one.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="dio_table")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class dto_entity {
    @Id
    private Integer id;
    private String name;
    private String address;

    private String username;
    private String password;
}
