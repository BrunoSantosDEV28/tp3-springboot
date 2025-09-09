package com.example.Demo.dto;

public record SupplierDTO(
        Long id,
        String name,
        String email,
        String phone,
        String address
) {}
