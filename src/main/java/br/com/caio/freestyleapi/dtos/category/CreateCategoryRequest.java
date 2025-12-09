package br.com.caio.freestyleapi.dtos.category;

import jakarta.validation.constraints.NotBlank;

public record CreateCategoryRequest(
        @NotBlank
        String name,

        @NotBlank
        String slug
) {}
