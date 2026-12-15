package wtf.foximus.FoxiGuard.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import wtf.foximus.FoxiGuard.model.Product;
import wtf.foximus.FoxiGuard.repository.ProductRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product createProduct(String name){

        if (productRepository.existsByName(name)){
            throw new IllegalArgumentException("Продукт уже есть");
        }

        Product product = new Product();
        product.setName(name);
        product.setApiSecret(UUID.randomUUID().toString());
        product.setActive(true);

        return productRepository.save(product);
    }

}
