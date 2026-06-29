package com.cognizant.jpademo.controller;

import com.cognizant.jpademo.model.Employee;
import com.cognizant.jpademo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class EmployeeController {

    @Autowired
    EmployeeService service;

    @PostMapping("/add")
    public String addEmployee(@RequestBody Employee employee){

        service.addEmployee(employee);

        return "Employee Added";
    }
}