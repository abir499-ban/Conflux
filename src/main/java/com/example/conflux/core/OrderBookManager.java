package com.example.conflux.core;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class OrderBookRegistry {
    private final Map<String, OrderBook> orderBookRegistry;
    public OrderBookRegistry(){
        this.orderBookRegistry = new HashMap<>();
    }
}
