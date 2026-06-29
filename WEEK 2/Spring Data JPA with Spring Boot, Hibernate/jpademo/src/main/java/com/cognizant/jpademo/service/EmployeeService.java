package com.cognizant.jpademo.service;

import com.cognizant.jpademo.model.Employee;
import com.cognizant.jpademo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository repository;

    public void addEmployee(Employee employee){
        repository.save(employee);
    }
}