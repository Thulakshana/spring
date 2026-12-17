
package com.example.basics_one.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
@Table(name="student") // sql server eke table eke nama
public class student_entity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // unique and auto incement
    private Integer id;
    private String name;
    private String address;

    public student_entity() { // no args constructor
    }

    public student_entity(Integer id, String name, String address) { // paramiterized constructor
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
