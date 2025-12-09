package br.com.caio.freestyleapi.dtos.cart;

import java.math.BigDecimal;

public record CartItemResponse(
        Long id,
        Integer quantity,
        ProductSummary product
) {
    public record ProductSummary(Long id, String name, BigDecimal price) {

    }
}
