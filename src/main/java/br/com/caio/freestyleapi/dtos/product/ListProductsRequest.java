package br.com.caio.freestyleapi.dtos.product;

import jakarta.validation.constraints.Min;

public record ListProductsRequest(
        @Min(1)
        int page,

        @Min(1)
        int limit,

        ListProductsFilterResponse filter
) {
    public ListProductsRequest {
        // values default similar ao TS service: page=1, limit=10
        if (page <= 0) page = 1;
        if (limit <= 0) limit = 10;
    }
}

