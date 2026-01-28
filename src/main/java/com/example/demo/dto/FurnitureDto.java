package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class FurnitureDto {
    private Long id;
    private String name;
    private BigDecimal price;
    private String category;
}
