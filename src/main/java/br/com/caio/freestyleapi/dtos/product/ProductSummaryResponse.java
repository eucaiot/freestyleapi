package br.com.caio.freestyleapi.dtos.product;

import java.math.BigDecimal;

public record ProductSummaryResponse(
        Long id,
        String name,
        String slug,
        BigDecimal price
) {}

