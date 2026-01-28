package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import lombok.Data;

import java.util.List;

@Data
public class CreateOrderRequest {
    @Email
    private String clientEmail;
    private List<Long> productIds;
}

