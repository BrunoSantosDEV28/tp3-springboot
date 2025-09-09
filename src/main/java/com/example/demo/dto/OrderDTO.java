package com.example.Demo.dto;

import java.math.BigDecimal;

public record OrderDTO(
        Long id,
        Long customerId,
        Long productId,
        Integer quantity,
        BigDecimal totalPrice
) {}
