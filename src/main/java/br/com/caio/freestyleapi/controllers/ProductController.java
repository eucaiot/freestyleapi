package br.com.caio.freestyleapi.controllers;

import br.com.caio.freestyleapi.domain.Product;
import br.com.caio.freestyleapi.dtos.BaseResponse;
import br.com.caio.freestyleapi.dtos.product.ProductResponse;
import br.com.caio.freestyleapi.dtos.PaginationResponse;
import br.com.caio.freestyleapi.exceptions.ProductException;
import br.com.caio.freestyleapi.mappers.ProductMapper;
import br.com.caio.freestyleapi.services.ProductService;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/getProductBySlug")
    public ResponseEntity<BaseResponse<ProductResponse>> getProductBySlug(@RequestParam String slug) throws ProductException {
        var result = productService.getProductBySlug(slug);

        var dto = ProductMapper.toProductResponse(result);
        var base = new BaseResponse<>(dto);
        return ResponseEntity.ok(base);
    }

    @GetMapping("/listProducts")
    public ResponseEntity<BaseResponse<List<ProductResponse>>> listProducts(@RequestParam(name = "categories_slug", required = false)
                                                                              List<String> categoriesSlug,
                                                                            @RequestParam String name,
                                                                            @RequestParam(defaultValue = "0") @PositiveOrZero int pageNumber,
                                                                            @RequestParam(defaultValue = "10") @Positive int pageSize) throws ProductException {

        Page<Product> products = productService.listProducts(categoriesSlug, name, pageNumber, pageSize);

        var dto = ProductMapper.toListProductsResponse(products.getContent());
        BaseResponse<List<ProductResponse>> response = new BaseResponse<>(dto, new PaginationResponse(products));
        return ResponseEntity.ok(response);
    }
}
