package br.com.caio.freestyleapi.dtos.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public record CreateProductRequest(
        @NotBlank
        String name,

        @NotBlank
        String slug,

        @NotBlank
        String description,

        @NotNull
        BigDecimal price,

        List<Long> categoryIds
) {}

