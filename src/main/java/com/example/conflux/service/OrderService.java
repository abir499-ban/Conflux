package com.example.conflux.service;

import com.example.conflux.common.enums.OrderStatus;
import com.example.conflux.common.enums.OrderTypes;
import com.example.conflux.common.mapper.OrderMapper;
import com.example.conflux.entity.Asset;
import com.example.conflux.entity.Order;
import com.example.conflux.repository.OrderRepository;
import com.example.conflux.specifications.OrderSpecifications;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    private OrderRepository repository;

    @Autowired
    public OrderService(OrderRepository repo){
        this.repository = repo;
    }

    public void createOrder(Order order){
        this.repository.save(order);
    }

    public Optional<Order> getOrderById(long id){
        return this.repository.findById(id);
    }

    public List<Order> getOrderByStatus(OrderStatus status){
        return this.repository.findByStatus(status);
    }

    public List<Order> getOrderByStatusAndSide(OrderStatus status, OrderTypes type){
        return this.repository.findByStatusAndSide(status, type);
    }

    public List<Order> getOrderByAssetId(long id){
        return this.repository.findByAsset_Id(id);
    }

    public List<Order> getOrderCompositeFilter(String code, OrderStatus status, OrderTypes side){
        Specification<Order> predicate = OrderSpecifications.hasCode(code);

        if(status != null) predicate = predicate.and(OrderSpecifications.hasStatus(status));

        if(side != null) predicate = predicate.and(OrderSpecifications.hasSide(side));

        return this.repository.findAll(predicate);

    }




}
