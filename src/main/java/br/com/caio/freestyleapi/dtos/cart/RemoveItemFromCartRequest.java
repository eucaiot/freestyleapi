package br.com.caio.freestyleapi.dtos.cart;

import jakarta.validation.constraints.NotNull;

public record RemoveItemFromCartRequest(
        @NotNull Long cartId,
        @NotNull Long cartItemId
) {}
