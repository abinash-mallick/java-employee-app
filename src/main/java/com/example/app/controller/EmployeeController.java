package com.example.app.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.app.model.Employee;
import com.example.app.repository.EmployeeRepository;

@RestController
@RequestMapping("/employees")

public class EmployeeController {

    private final EmployeeRepository repository;

    public EmployeeController(EmployeeRepository repository){
        this.repository=repository;
    }

    @GetMapping
    public List<Employee> getEmployees(){
        return repository.findAll();
    }

    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee){
        return repository.save(employee);
    }

}