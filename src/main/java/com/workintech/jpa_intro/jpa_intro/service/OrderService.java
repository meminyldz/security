package com.workintech.jpa_intro.jpa_intro.service;

import com.workintech.jpa_intro.jpa_intro.entity.Order;

import java.util.List;

public interface OrderService  {
    Order saveOrder(Order order) ;

    List<Order> getAllOrders() ;
}
