package com.example.demo.controller;

import com.example.demo.dto.CreateOrderRequest;
import com.example.demo.dto.FurnitureDto;
import com.example.demo.dto.OrderResponseDto;
import com.example.demo.model.Furniture;
import com.example.demo.model.Order;
import com.example.demo.repository.FurnitureRepository;
import com.example.demo.repository.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderRepository orderRepository;
    private final FurnitureRepository furnitureRepository;

    @PostMapping
    public Order createOrder(@RequestBody CreateOrderRequest request) {

        List<Furniture> products =
                furnitureRepository.findAllById(request.getProductIds());

        if (products.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Product list is empty"
            );
        }

        BigDecimal totalAmount = products.stream()
                .map(Furniture::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = Order.builder()
                .clientEmail(request.getClientEmail())
                .products(products)
                .totalAmount(totalAmount)
                .orderDate(new Date())
                .build();

        return orderRepository.save(order);
    }

    @GetMapping
    @Transactional
    public List<OrderResponseDto> getOrdersByEmail(@RequestParam String email) {
        List<Order> orders = orderRepository.findByClientEmail(email);
        return orders.stream().map(order -> new OrderResponseDto(
                order.getId(),
                order.getClientEmail(),
                order.getTotalAmount(),
                order.getOrderDate(),
                order.getProducts().stream()
                        .map(f -> new FurnitureDto(f.getId(), f.getName(), f.getPrice(), f.getCategory()))
                        .toList()
        )).toList();
    }
}

