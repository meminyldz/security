package com.workintech.jpa_intro.jpa_intro.repository;

import com.workintech.jpa_intro.jpa_intro.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> { }