package br.com.caio.freestyleapi.mappers;

import br.com.caio.freestyleapi.domain.Category;
import br.com.caio.freestyleapi.domain.Product;
import br.com.caio.freestyleapi.dtos.product.CategorySummaryResponse;
import br.com.caio.freestyleapi.dtos.product.ProductResponse;
import br.com.caio.freestyleapi.dtos.product.ProductSummaryResponse;

import java.util.List;
import java.util.stream.Collectors;

public final class ProductMapper {

    private ProductMapper() {}

    public static CategorySummaryResponse toCategorySummary(Category c) {
        if (c == null) return null;
        return new CategorySummaryResponse(c.getId(), c.getName(), c.getSlug());
    }

    public static ProductSummaryResponse toProductSummary(Product p) {
        if (p == null) return null;
        return new ProductSummaryResponse(p.getId(), p.getName(), p.getSlug(), p.getPrice());
    }

    public static ProductResponse toProductResponse(Product p) {
        if (p == null) return null;
        List<CategorySummaryResponse> cats = p.getCategories() == null
                ? List.of()
                : p.getCategories().stream().map(ProductMapper::toCategorySummary).collect(Collectors.toList());

        return new ProductResponse(
                p.getId(),
                p.getName(),
                p.getSlug(),
                p.getDescription(),
                p.getPrice(),
                cats
        );
    }

    public static List<ProductResponse> toListProductsResponse(List<Product> products) {
        List<ProductResponse> dtoList = products == null
                ? List.of()
                : products.stream().map(ProductMapper::toProductResponse).collect(Collectors.toList());
        return dtoList;
    }
}
