package com.example.conflux.controller;

import com.example.conflux.common.dto.CreateOrderRequest;
import com.example.conflux.common.enums.OrderStatus;
import com.example.conflux.common.enums.OrderTypes;
import com.example.conflux.common.mapper.OrderMapper;
import com.example.conflux.entity.Asset;
import com.example.conflux.entity.Order;
import com.example.conflux.service.AssetService;
import com.example.conflux.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/order")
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

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(
            @PathVariable("id") long id
    ){
        Optional<Order> order = this.orderService.getOrderById(id);
        if(order.isPresent()) return ResponseEntity.ok(order.get());
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/asset/{code}")
    public ResponseEntity<?> getOrderWithAssetCode(
            @PathVariable(value = "code", required = true) String code,
            @RequestParam(value = "status", required = false)OrderStatus status,
            @RequestParam(value = "type", required = false)OrderTypes side
            ){
        return ResponseEntity.ok(this.orderService.getOrderCompositeFilter(code, status, side));

    }


}
