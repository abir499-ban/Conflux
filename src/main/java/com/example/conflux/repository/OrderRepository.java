package com.example.conflux.repository;

import com.example.conflux.common.enums.OrderStatus;
import com.example.conflux.common.enums.OrderTypes;
import com.example.conflux.entity.Asset;
import com.example.conflux.entity.Order;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order , Long>, JpaSpecificationExecutor<Order> {
    List<Order>  findBySide(OrderTypes type);
    @EntityGraph(attributePaths = "asset")
    List<Order> findByStatus(OrderStatus status);
    List<Order> findByStatusAndSide(OrderStatus status, OrderTypes type);
    @EntityGraph(attributePaths = "asset")
    List<Order> findByAsset_Id(long id);
}
