package br.com.caio.freestyleapi.controllers.admin;

import br.com.caio.freestyleapi.dtos.BaseResponse;
import br.com.caio.freestyleapi.dtos.category.CategoryResponse;
import br.com.caio.freestyleapi.dtos.category.CreateCategoryRequest;
import br.com.caio.freestyleapi.dtos.category.DeleteCategoryRequest;
import br.com.caio.freestyleapi.dtos.category.UpdateCategoryRequest;
import br.com.caio.freestyleapi.dtos.PaginationResponse;
import br.com.caio.freestyleapi.exceptions.CategoryException;
import br.com.caio.freestyleapi.mappers.CategoryMapper;
import br.com.caio.freestyleapi.services.CategoryService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/categories")
public class AdminCategoryController {

    private final CategoryService categoryService;

    public AdminCategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/createCategory")
    public ResponseEntity<BaseResponse<CategoryResponse>> createCategory(@Valid @RequestBody CreateCategoryRequest body) {
        var result = categoryService.createCategory(body.name(), body.slug());
        var dto = CategoryMapper.toResponse(result);
        return ResponseEntity.ok(new BaseResponse<>(dto));
    }

    @GetMapping("/getCategoryById")
    public ResponseEntity<BaseResponse<CategoryResponse>> getCategoryById(@RequestParam String id) throws CategoryException {
        var result = categoryService.getCategoryById(Long.parseLong(id));
        var dto = CategoryMapper.toResponse(result);
        return ResponseEntity.ok(new BaseResponse<>(dto));
    }

    @PostMapping("/updateCategory")
    public ResponseEntity<BaseResponse<CategoryResponse>> updateCategory(@Valid @RequestBody UpdateCategoryRequest body) throws CategoryException {
        Long id = Long.parseLong(body.id().toString());
        String name = body.name();
        String slug = body.slug();

        var result = categoryService.updateCategory(id, name, slug);
        var dto = CategoryMapper.toResponse(result);
        return ResponseEntity.ok(new BaseResponse<>(dto));
    }

    @PostMapping("/deleteCategory")
    public ResponseEntity<Void> deleteCategory(@Valid @RequestBody DeleteCategoryRequest body) {
        Long id = body.id();
        categoryService.deleteCategory(id);
        return ResponseEntity.ok().build();
    }
}
