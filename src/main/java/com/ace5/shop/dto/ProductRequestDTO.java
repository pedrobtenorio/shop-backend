package com.ace5.shop.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProductRequestDTO(
        @NotBlank(message = "O nome é um campo obrigatório.")
        String name,

        String description,

        @NotNull(message = "O preço é um campo obrigatório.")
        @Positive(message = "O preço deve ser positivo.")
        BigDecimal price,

        @NotNull(message = "A quantidade no estoque é um campo obrigatório.")
        @Positive(message = "A quantidade no estoque deve ser positiva.")
        Integer stockQuantity
) {}