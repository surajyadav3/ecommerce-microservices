package com.ecommerce.orderservice.controller;

import com.ecommerce.orderservice.client.ProductClient;
import com.ecommerce.orderservice.model.Order;
import com.ecommerce.orderservice.model.ProductResponse;
import com.ecommerce.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderRepository orderRepository;
    private final ProductClient productClient;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order createOrder(@RequestBody Order order) {
        // Inter-service call: Check product price and availability
        ProductResponse product = productClient.getProductById(order.getProductId());
        
        // Simple logic to calculate total (in real app, check if product exists)
        order.setTotalAmount(product.getPrice() * order.getQuantity());
        
        return orderRepository.save(order);
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
