package com.workintech.jpa_intro.jpa_intro.controller;

import com.workintech.jpa_intro.jpa_intro.entity.Employee;
import com.workintech.jpa_intro.jpa_intro.repository.EmployeeRepository;
import com.workintech.jpa_intro.jpa_intro.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/save")
    public Employee save(@RequestBody Employee employee) {
        return employeeService.saveEmployee(employee);
    }

    @GetMapping("/")
    public List<Employee> findAll(){
        return employeeService.getAllEmployees();
    }

}
