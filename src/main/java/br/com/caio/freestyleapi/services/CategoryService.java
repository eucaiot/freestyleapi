package br.com.caio.freestyleapi.services;

import br.com.caio.freestyleapi.domain.Category;
import br.com.caio.freestyleapi.exceptions.CategoryException;
import br.com.caio.freestyleapi.repository.CategoryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category createCategory(String name, String slug) {
        Category category = new Category(name, slug);
        return categoryRepository.save(category);
    }

    public Category getCategoryById(Long id) throws CategoryException {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryException("Category not found", HttpStatus.NOT_FOUND.value()));
    }

    public Category getCategoryBySlug(String slug) throws CategoryException {
        return categoryRepository.findBySlug(slug)
                .orElseThrow(() -> new CategoryException("Category not found", HttpStatus.NOT_FOUND.value()));
    }

    public Category updateCategory(Long id, String name, String slug) throws CategoryException {
        Category category = getCategoryById(id);

        if (name != null) category.setName(name);
        if (slug != null) category.setSlug(slug);
        return categoryRepository.save(category);
    }

    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }

    public Page<Category> listCategories(int page, int limit) {
        Pageable pageRequest = PageRequest.of(page, limit, Sort.by("name").ascending());

        return categoryRepository.findAll(pageRequest);
    }

    public List<Category> listCategoriesById(List<Long> categoryIds) {
        return categoryRepository.findAllById(categoryIds);
    }
}

