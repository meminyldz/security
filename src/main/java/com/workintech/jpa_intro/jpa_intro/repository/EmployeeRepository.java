package com.workintech.jpa_intro.jpa_intro.repository;

import com.workintech.jpa_intro.jpa_intro.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> { }
