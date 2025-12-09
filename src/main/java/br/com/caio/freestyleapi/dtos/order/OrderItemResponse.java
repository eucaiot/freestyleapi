package br.com.caio.freestyleapi.dtos.order;

import br.com.caio.freestyleapi.dtos.product.ProductSummaryResponse;

import java.math.BigDecimal;

public record OrderItemResponse(
        Long id,
        int quantity,
        BigDecimal price,
        ProductSummaryResponse product,
        BigDecimal total
) {}

