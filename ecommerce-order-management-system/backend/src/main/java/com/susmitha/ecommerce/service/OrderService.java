package com.susmitha.ecommerce.service;

import com.susmitha.ecommerce.dto.OrderRequest;
import com.susmitha.ecommerce.exception.ResourceNotFoundException;
import com.susmitha.ecommerce.model.*;
import com.susmitha.ecommerce.repo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final CustomerOrderRepository orderRepository;
    private final ProductRepository productRepository;

    public CustomerOrder createOrder(OrderRequest request) {
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        if (product.getStock() < request.quantity()) {
            throw new RuntimeException("Insufficient stock");
        }

        product.setStock(product.getStock() - request.quantity());
        productRepository.save(product);

        CustomerOrder order = CustomerOrder.builder()
                .customerName(request.customerName())
                .customerEmail(request.customerEmail())
                .product(product)
                .quantity(request.quantity())
                .totalAmount(product.getPrice() * request.quantity())
                .orderDate(LocalDateTime.now())
                .status(OrderStatus.CREATED)
                .build();

        return orderRepository.save(order);
    }

    public List<CustomerOrder> getOrders() {
        return orderRepository.findAll();
    }

    public CustomerOrder getOrder(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
    }
}
