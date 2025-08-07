package com.example.similarproducts.applications.service;

import com.example.similarproducts.domain.model.ProductDetail;
import com.example.similarproducts.domain.port.ProductApiPort;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductApiPort productApiPort;

    public ProductService(ProductApiPort productApiPort) {
        this.productApiPort = productApiPort;
    }

    @Cacheable("similarProducts")
    public List<ProductDetail> getSimilarProductDetails(String productId) {

        List<String> ids = productApiPort.getSimilarProductIds(productId);

        return ids.parallelStream()
                .map(productApiPort::getProductById)
                .toList();
    }
}
