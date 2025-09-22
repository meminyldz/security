package com.workintech.jpa_intro.jpa_intro.service;

import com.workintech.jpa_intro.jpa_intro.entity.Customer;

import java.util.List;

public interface CustomerService {

    Customer saveCustomer(Customer customer);

    List<Customer> getAllCustomers();
}
