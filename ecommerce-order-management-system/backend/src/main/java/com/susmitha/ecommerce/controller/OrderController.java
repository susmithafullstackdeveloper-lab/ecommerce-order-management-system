package com.susmitha.ecommerce.controller;

import com.susmitha.ecommerce.dto.OrderRequest;
import com.susmitha.ecommerce.model.CustomerOrder;
import com.susmitha.ecommerce.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public CustomerOrder createOrder(@Valid @RequestBody OrderRequest request) {
        return orderService.createOrder(request);
    }

    @GetMapping
    public List<CustomerOrder> getOrders() {
        return orderService.getOrders();
    }

    @GetMapping("/{id}")
    public CustomerOrder getOrder(@PathVariable Long id) {
        return orderService.getOrder(id);
    }
}
