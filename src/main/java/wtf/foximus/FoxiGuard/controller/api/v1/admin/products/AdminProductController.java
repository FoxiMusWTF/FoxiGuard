package wtf.foximus.foxiguard.controller.api.v1.admin.products;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import wtf.foximus.foxiguard.dto.CreateProductRequest;
import wtf.foximus.foxiguard.dto.ProductResponse;
import wtf.foximus.foxiguard.model.Product;
import wtf.foximus.foxiguard.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/products")
@RequiredArgsConstructor
public class AdminProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@RequestBody CreateProductRequest request) {
        Product product = productService.createProduct(request.getName());

        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setApiSecret(product.getApiSecret());
        response.setActive(product.isActive());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts(){
        List<ProductResponse> products = productService.getAllProducts().stream()
                .map(product -> {
                    ProductResponse response = new ProductResponse();
                    response.setId(product.getId());
                    response.setName(product.getName());
                    response.setActive(product.isActive());
                    return response;
                })
                .toList();
        return ResponseEntity.ok(products);
    }

}