package br.com.caio.freestyleapi.services;

import br.com.caio.freestyleapi.domain.Category;
import br.com.caio.freestyleapi.domain.Product;
import br.com.caio.freestyleapi.dtos.product.CreateProductRequest;
import br.com.caio.freestyleapi.dtos.product.UpdateProductRequest;
import br.com.caio.freestyleapi.exceptions.ProductException;
import br.com.caio.freestyleapi.repository.CategoryRepository;
import br.com.caio.freestyleapi.repository.ProductRepository;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryService categoryService;

    public ProductService(ProductRepository productRepository, CategoryService categoryService) {
        this.productRepository = productRepository;
        this.categoryService = categoryService;
    }

    public Product createProduct(CreateProductRequest productRequest) {
        List<Category> categories = categoryService.listCategoriesById(productRequest.categoryIds());

        Product product = new Product(
                productRequest.name(),
                productRequest.slug(),
                productRequest.description(),
                productRequest.price(),
                categories);

        return productRepository.save(product);
    }

    public Product getProductById(Long id) throws ProductException {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductException("Product not found", HttpStatus.NOT_FOUND.value()));
    }

    public Product getProductBySlug(String slug) throws ProductException {
        return productRepository.findBySlug(slug)
                .orElseThrow(() -> new ProductException("Product not found", HttpStatus.NOT_FOUND.value()));
    }

    public Product updateProduct(UpdateProductRequest productRequest) throws ProductException {

        Product product = getProductById(productRequest.id());

        if (productRequest.name() != null) product.setName(productRequest.name());
        if (productRequest.slug() != null) product.setSlug(productRequest.slug());
        if (productRequest.description() != null) product.setDescription(productRequest.description());
        if (productRequest.price() != null) product.setPrice(productRequest.price());
        if (productRequest.categoryIds() != null) {
            List<Category> categories = categoryService.listCategoriesById(productRequest.categoryIds());
            product.setCategories(categories);
        }

        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public Page<Product> listProducts(List<String> categoriesSlug, String filterName, int page, int size) throws ProductException {
        PageRequest pageRequest = PageRequest.of(page, size);

        if ((categoriesSlug == null || categoriesSlug.isEmpty()) && filterName.isBlank()) {
            throw new ProductException("", HttpStatus.BAD_REQUEST.value());
        }

        if (filterName.isBlank()) {
            return productRepository.findByCategories_SlugIn(categoriesSlug, pageRequest);
        }

        if (categoriesSlug == null || categoriesSlug.isEmpty()) {
            return productRepository.findByNameContaining(filterName, pageRequest);
        }

        return productRepository.findByNameContainingAndCategories_SlugIn(filterName, categoriesSlug, pageRequest);
    }
}

