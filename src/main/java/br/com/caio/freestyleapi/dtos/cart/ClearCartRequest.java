package br.com.caio.freestyleapi.dtos.cart;

import jakarta.validation.constraints.NotNull;

public record ClearCartRequest(
        @NotNull Long cartId
) {}
