package com.example.Demo.dto;

import java.math.BigDecimal;

public record ProductDTO(
        Long id,
        String sku,
        String name,
        String description,
        BigDecimal price,
        Integer stockQuantity
) {}
