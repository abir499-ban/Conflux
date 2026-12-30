package com.example.conflux.common.mapper;

import com.example.conflux.core.OrderBookEntry;
import com.example.conflux.entity.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderBookEntryMapper{

    public OrderBookEntry mapp(Order order){
        return new OrderBookEntry(
                order.getPrice(),
                order.getCreatedAt(),
                order.getId(),
                order.getRemainingUnits()
        );
    }

}
