package com.workintech.jpa_intro.jpa_intro.repository;

import com.workintech.jpa_intro.jpa_intro.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> { }