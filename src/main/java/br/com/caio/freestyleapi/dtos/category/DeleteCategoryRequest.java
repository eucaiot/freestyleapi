package br.com.caio.freestyleapi.dtos.category;

import jakarta.validation.constraints.NotNull;

public record DeleteCategoryRequest(
        @NotNull
        Long id
) {}
