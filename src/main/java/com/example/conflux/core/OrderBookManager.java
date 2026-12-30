package com.example.conflux.core;

import com.example.conflux.common.enums.OrderTypes;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class OrderBookManager {
    private final Map<String, OrderBook> orderBookRegistry;
    public OrderBookManager(){
        this.orderBookRegistry = new HashMap<>();
    }
    public OrderBook getOrderBook(String code) throws Exception {
        return this.orderBookRegistry.get(code);
    }

    public void createOrderBookIfNotExists(String code){
        if(!orderBookRegistry.containsKey(code)) orderBookRegistry.put(code, new OrderBook(code));
    }

    public void addOrderBook(String code, OrderBookEntry e, OrderTypes side){
        createOrderBookIfNotExists(code);

        orderBookRegistry.get(code).addOrder(e, side);

    }

}
