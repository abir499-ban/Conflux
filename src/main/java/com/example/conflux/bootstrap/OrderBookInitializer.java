package com.example.conflux.bootstrap;

import com.example.conflux.common.enums.OrderStatus;
import com.example.conflux.common.mapper.OrderBookEntryMapper;
import com.example.conflux.core.OrderBookEntry;
import com.example.conflux.core.OrderBookManager;
import com.example.conflux.entity.Order;
import com.example.conflux.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderBookInitializer implements CommandLineRunner {
    private final OrderBookManager manager;
    private final OrderBookEntryMapper mapper;
    private final OrderService svc;

    @Autowired
    public OrderBookInitializer(OrderBookManager manager, OrderBookEntryMapper mapper, OrderService svc){
        this.manager = manager;
        this.mapper = mapper;
        this.svc = svc;
    }

    @Override
    public void run(String... args){
        List<Order> orders = this.svc.getOrderByStatus(OrderStatus.OPEN);
        for(Order order : orders){
            String code = order.getAsset().getCode();
            OrderBookEntry e = mapper.mapp(order);
            manager.addOrderBook(code,e,order.getSide());
        }
    }

}
