package br.com.caio.freestyleapi.dtos.product;

import java.util.List;

public record ListProductsFilterResponse(
        String name,                // busca parcial no nome
        List<String> categoriesSlug // lista de slugs para filtrar por categorias
) {}

