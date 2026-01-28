package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
public class OrderResponseDto {
    private Long id;
    private String clientEmail;
    private BigDecimal totalAmount;
    private Date orderDate;
    private List<FurnitureDto> products;
}
