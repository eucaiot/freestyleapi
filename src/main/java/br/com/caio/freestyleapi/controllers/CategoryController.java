package br.com.caio.freestyleapi.controllers;

import br.com.caio.freestyleapi.domain.Category;
import br.com.caio.freestyleapi.dtos.category.CategoryResponse;
import br.com.caio.freestyleapi.exceptions.CategoryException;
import br.com.caio.freestyleapi.mappers.CategoryMapper;
import br.com.caio.freestyleapi.services.CategoryService;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/getCategoryBySlug")
    public ResponseEntity<CategoryResponse> getCategoryBySlug(@RequestParam String slug) throws CategoryException {
        Category result = categoryService.getCategoryBySlug(slug);
        CategoryResponse response = CategoryMapper.toResponse(result);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/listCategories")
    public ResponseEntity<?> listCategories(
            @RequestParam(defaultValue = "0") @PositiveOrZero int pageNumber,
            @RequestParam(defaultValue = "10") @Positive int pageSize) {

        var result = categoryService.listCategories(pageNumber, pageSize);
        return ResponseEntity.ok(result);
    }
}
