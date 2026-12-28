package com.example.conflux.service;

import com.example.conflux.common.mapper.OrderMapper;
import com.example.conflux.entity.Order;
import com.example.conflux.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private OrderRepository repository;

    public OrderService(OrderRepository repo){
        this.repository = repo;
    }

    public void createOrder(Order order){
        this.repository.save(order);
    }



}
