package com.example.similarproducts.domain.port;


import com.example.similarproducts.domain.model.ProductDetail;

import java.util.List;

public interface ProductApiPort {
    List<String> getSimilarProductIds(String productId);
    ProductDetail getProductById(String productId);
}
