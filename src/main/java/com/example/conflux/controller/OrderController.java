package com.example.conflux.controller;

import com.example.conflux.common.dto.CreateOrderRequest;
import com.example.conflux.common.mapper.OrderMapper;
import com.example.conflux.entity.Asset;
import com.example.conflux.entity.Order;
import com.example.conflux.service.AssetService;
import com.example.conflux.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/conflux/v1/order")
public class OrderController {
    private final  AssetService assetService;
    private  final OrderService orderService;
    private final OrderMapper mapper;

    @Autowired
    public OrderController(AssetService assetService, OrderService orderService, OrderMapper mapper) {
        this.assetService = assetService;
        this.orderService = orderService;
        this.mapper = mapper;
    }

    @PostMapping()
    public ResponseEntity<String> createOrder(
            @Valid @RequestBody CreateOrderRequest req
    ) {
        Optional<Asset> asset = this.assetService.getAssetByCode(req.code());
        if(asset.isEmpty())
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No asset with %s code found".formatted(req.code()));

        Order order = this.mapper.toEntity(req);
        order.setAsset(asset.get());
        this.orderService.createOrder(order);
        return ResponseEntity.status(HttpStatus.CREATED).body("Order created");
    }


}
