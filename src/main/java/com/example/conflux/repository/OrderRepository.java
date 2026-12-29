package com.example.conflux.repository;

import com.example.conflux.common.enums.OrderStatus;
import com.example.conflux.common.enums.OrderTypes;
import com.example.conflux.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order , Long> {
    Optional<Order>  findBySide(OrderTypes type);
    List<Order> findByStatus(OrderStatus status);
    List<Order> findByStatusAndSide(OrderStatus status, OrderTypes type);
}
