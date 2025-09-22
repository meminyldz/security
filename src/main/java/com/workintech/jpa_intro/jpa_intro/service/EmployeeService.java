package com.workintech.jpa_intro.jpa_intro.service;

import com.workintech.jpa_intro.jpa_intro.entity.Employee;

import java.util.List;

public interface EmployeeService {

    Employee saveEmployee(Employee employee);

    List<Employee> getAllEmployees();
}
