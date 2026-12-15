package wtf.foximus.FoxiGuard.controller.api.v1.admin.products;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import wtf.foximus.FoxiGuard.dto.CreateProductRequest;
import wtf.foximus.FoxiGuard.dto.ProductResponse;
import wtf.foximus.FoxiGuard.model.Product;
import wtf.foximus.FoxiGuard.service.ProductService;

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
}