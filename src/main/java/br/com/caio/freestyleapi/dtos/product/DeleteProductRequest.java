package br.com.caio.freestyleapi.dtos.product;

import jakarta.validation.constraints.NotNull;

public record DeleteProductRequest(
        @NotNull
        Long id
) {}
