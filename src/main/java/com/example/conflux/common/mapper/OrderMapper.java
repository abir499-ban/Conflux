package com.example.conflux.common.mapper;

import com.example.conflux.entity.Order;
import com.example.conflux.common.dto.CreateOrderRequest;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper implements BaseMapper<Order, CreateOrderRequest, Order> {
    @Override
    public Order toEntity(CreateOrderRequest req){
        Order order = new Order();
        order.setOriginalUnits(req.units());
        order.setRemainingUnits(req.units());
        order.setSide(req.type());
        order.setPrice(req.price());
        return order;
    }

    @Override
    public Order toDTO(Order order){
        return order;
    }

}
