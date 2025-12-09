package br.com.caio.freestyleapi.controllers.admin;

import br.com.caio.freestyleapi.domain.Product;
import br.com.caio.freestyleapi.dtos.BaseResponse;
import br.com.caio.freestyleapi.dtos.product.CreateProductRequest;
import br.com.caio.freestyleapi.dtos.product.DeleteProductRequest;
import br.com.caio.freestyleapi.dtos.product.ProductResponse;
import br.com.caio.freestyleapi.dtos.product.UpdateProductRequest;
import br.com.caio.freestyleapi.dtos.PaginationResponse;
import br.com.caio.freestyleapi.exceptions.ProductException;
import br.com.caio.freestyleapi.mappers.ProductMapper;
import br.com.caio.freestyleapi.services.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/products")
public class AdminProductController {

    private final ProductService productService;

    public AdminProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/createProduct")
    public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody CreateProductRequest body) {
        var result = productService.createProduct(body);

        var dto = ProductMapper.toProductResponse(result);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/getProductById")
    public ResponseEntity<ProductResponse> getProductById(@RequestParam Long id) throws ProductException {
        var result = productService.getProductById(id);

        var dto = ProductMapper.toProductResponse(result);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/updateProduct")
    public ResponseEntity<ProductResponse> updateProduct(@Valid @RequestBody UpdateProductRequest body) throws ProductException {

        var result = productService.updateProduct(body);
        var dto = ProductMapper.toProductResponse(result);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/deleteProduct")
    public ResponseEntity<String> deleteProduct(@Valid @RequestBody DeleteProductRequest body) {
        productService.deleteProduct(body.id());
        return ResponseEntity.ok("Product deleted successfully");
    }

    @GetMapping("/listProducts")
    public ResponseEntity<BaseResponse<List<ProductResponse>>> listProducts(
            @RequestParam(defaultValue = "0") @PositiveOrZero int pageNumber,
            @RequestParam(defaultValue = "10") @Positive int pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(name = "categories_slug", required = false) List<String> categoriesSlug) throws ProductException {

        var result = productService.listProducts(categoriesSlug, name, pageNumber, pageSize);

        var dto = ProductMapper.toListProductsResponse(result.getContent());
        var response = new BaseResponse<>(dto, new PaginationResponse(result));
        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/listProducts.csv", produces = "text/plain")
    public ResponseEntity<String> listProductsCsv(@RequestParam(defaultValue = "0") @PositiveOrZero int pageNumber,
                                                  @RequestParam(defaultValue = "10") @Positive int pageSize,
                                                  @RequestParam(required = false) String name,
                                                  @RequestParam(name = "categories_slug", required = false) List<String> categoriesSlug)
                                                    throws ProductException {

        var result = productService.listProducts(categoriesSlug, name, pageNumber, pageSize);
        List<Product> products = result.getContent();

        // Lógica de formatação CSV dentro do Controller
        StringBuilder csv = new StringBuilder();
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            csv.append(p.getName()).append(",")
                    .append(p.getSlug()).append(",")
                    .append(p.getDescription()).append(",")
                    .append(p.getPrice());

            // Adiciona quebra de linha se não for o último (simulando o join('\n'))
            if (i < products.size() - 1) {
                csv.append("\n");
            }
        }

        return ResponseEntity.ok(csv.toString());
    }
}
