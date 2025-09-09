package com.example.Demo.dto;

public record EmployeeDTO(
        Long id,
        String name,
        String email,
        String role,
        Double salary
) {}
