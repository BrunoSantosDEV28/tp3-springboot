package com.example.Demo.dto;

public record CustomerDTO(
        Long id,
        String name,
        String email,
        String phone,
        String address
) {}
