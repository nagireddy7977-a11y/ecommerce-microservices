package com.ecommerce.order_service.controller;

import com.ecommerce.order_service.dto.OrderRequestDTO;
import com.ecommerce.order_service.dto.OrderResponseDTO;
import com.ecommerce.order_service.entity.Order;
import com.ecommerce.order_service.service.OrderService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@Slf4j
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<OrderResponseDTO> createOrder(@Valid  @RequestBody OrderRequestDTO dto){
        log.info("API called: create order");
        return ResponseEntity.ok(service.createOrder(dto));
    }

    @GetMapping
    public ResponseEntity<List<OrderResponseDTO>> getAllOrders(){
        log.info("API called: get all orders");
        return ResponseEntity.ok(service.getAllOrders());
    }

    public ResponseEntity<OrderResponseDTO> getOrderById(@Valid @PathVariable Long id){
        log.info("API called: get order by id");
        return ResponseEntity.ok(service.getOrderById(id));
    }
}
