package br.com.caio.freestyleapi.dtos.category;

import jakarta.validation.constraints.NotNull;

public record UpdateCategoryRequest(
        @NotNull
        Long id,
        String name,
        String slug
) {}
