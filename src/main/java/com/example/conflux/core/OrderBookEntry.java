package com.example.conflux.core;

import java.math.BigDecimal;
import java.time.Instant;

public class OrderBookEntry {
    private final BigDecimal price;
    private final Instant timestamp;
    private final long id;
    private int remUnits;

    public OrderBookEntry(BigDecimal price , Instant timestamp, long id, int remUnits){
        this.price = price;
        this.timestamp = timestamp;
        this.id = id;
        this.remUnits = remUnits;
    }

    public int getRemUnits() {
        return remUnits;
    }

    public void setRemUnits(int units) {
        this.remUnits = units;
    }

    public long getId() {
        return id;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
