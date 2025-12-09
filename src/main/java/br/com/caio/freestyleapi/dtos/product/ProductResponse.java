package br.com.caio.freestyleapi.dtos.product;

import java.math.BigDecimal;
import java.util.List;

public record ProductResponse(
        Long id,
        String name,
        String slug,
        String description,
        BigDecimal price,
        List<CategorySummaryResponse> categories
) {}

