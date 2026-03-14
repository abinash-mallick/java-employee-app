package com.example.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {

    @Id
    private Long id;
    private String name;
    private String role;

    public Employee(){}

    public Employee(Long id,String name,String role){
        this.id=id;
        this.name=name;
        this.role=role;
    }

    public Long getId(){ return id; }
    public String getName(){ return name; }
    public String getRole(){ return role; }

    public void setId(Long id){ this.id=id; }
    public void setName(String name){ this.name=name; }
    public void setRole(String role){ this.role=role; }
}