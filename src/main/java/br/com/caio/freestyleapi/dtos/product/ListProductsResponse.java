package br.com.caio.freestyleapi.dtos.product;

import java.util.List;

public record ListProductsResponse(
        List<ProductResponse> products
) {}
