package com.example.conflux.core;

import com.example.conflux.common.enums.OrderTypes;

import java.util.Comparator;
import java.util.Optional;
import java.util.PriorityQueue;

public class OrderBook {
    private final String assetCode;
    private final PriorityQueue<OrderBookEntry> bidBook;
    private final PriorityQueue<OrderBookEntry> askBook;

    public OrderBook(String code){
        this.assetCode = code;
        this.bidBook = new PriorityQueue<>(OrderBook.maxHeapComp());
        this.askBook = new PriorityQueue<>(OrderBook.minHeapComp());
    }


    public static Comparator<OrderBookEntry> minHeapComp(){
        return (a,b)->{

            int flag = a.getPrice().compareTo(b.getPrice());
            if(flag != 0) return flag;
            return a.getTimestamp().compareTo(b.getTimestamp());
        };
    }

    public static Comparator<OrderBookEntry> maxHeapComp(){
        return (a,b)->{
            int flag = b.getPrice().compareTo(a.getPrice());
            if(flag != 0) return flag;
            return a.getTimestamp().compareTo(b.getTimestamp());
        };
    }

    public String getAssetCode(){
        return this.assetCode;
    }

    public boolean addOrder(OrderBookEntry order, OrderTypes side){
        switch (side){
            case OrderTypes.BID -> {
                this.bidBook.offer(order);
                return true;
            }
            case OrderTypes.ASK -> {
                this.askBook.offer(order);
                return true;
            }default->{
                return false;
            }
        }
    }

    public Optional<OrderBookEntry> getBestBid(){
        return Optional.ofNullable(this.bidBook.peek());
    }

    public Optional<OrderBookEntry> getBestAsk(){
        return Optional.ofNullable(this.askBook.peek());
    }

    public boolean popBestAsk(){
        return Optional.ofNullable(this.askBook.poll()).isPresent();
    }

    public boolean popBestBid(){
        return Optional.ofNullable(this.bidBook.poll()).isPresent();
    }
}
