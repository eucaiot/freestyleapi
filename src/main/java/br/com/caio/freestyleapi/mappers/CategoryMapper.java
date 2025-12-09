package br.com.caio.freestyleapi.mappers;

import br.com.caio.freestyleapi.domain.Category;
import br.com.caio.freestyleapi.dtos.category.CategoryResponse;

import java.util.List;

public class CategoryMapper {

    private CategoryMapper() {
    }

    public static CategoryResponse toResponse(Category category) {
        if (category == null) {
            return null;
        }

        return new CategoryResponse(
                category.getName(),
                category.getSlug()
        );
    }

    public static List<CategoryResponse> toResponseList(List<Category> categories) {

        return categories.stream()
                .map(CategoryMapper::toResponse)
                .toList();
    }
}

