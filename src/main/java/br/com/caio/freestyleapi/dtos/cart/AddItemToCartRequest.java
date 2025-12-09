package br.com.caio.freestyleapi.dtos.cart;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AddItemToCartRequest(

        @NotNull
        Long productId,

        @NotNull
        @Positive
        Integer quantity,

        Long customerId
) {}
