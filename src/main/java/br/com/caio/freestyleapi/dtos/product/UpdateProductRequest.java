package br.com.caio.freestyleapi.dtos.product;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public record UpdateProductRequest(
        @NotNull
        Long id,
        String name,
        String slug,
        String description,
        BigDecimal price,
        List<Long> categoryIds
) {}

