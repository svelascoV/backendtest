package com.example.similarproducts.infrastructure.out.api;


import com.example.similarproducts.domain.exception.ExternalServiceException;
import com.example.similarproducts.domain.exception.ProductNotFoundException;
import com.example.similarproducts.domain.model.ProductDetail;
import com.example.similarproducts.domain.port.ProductApiPort;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Component
public class ProductApiAdapter implements ProductApiPort {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public ProductApiAdapter(RestTemplate restTemplate, @Value("${external.product-api.base-url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    @Override
    public List<String> getSimilarProductIds(String productId) {
        try {
            String[] ids = restTemplate.getForObject(
                    baseUrl + "/product/" + productId + "/similarids",
                    String[].class
            );
            return ids != null ? Arrays.asList(ids) : List.of();
        } catch (HttpClientErrorException.NotFound e) {
            throw new ProductNotFoundException(productId);
        } catch (RestClientException e) {
            throw new ExternalServiceException("Failed to get product: " + productId, e);
        }

    }

    @Override
    @CircuitBreaker(name = "productApi")
    @Retry(name = "productApi")
    public ProductDetail getProductById(String productId) {
        try {
            return restTemplate.getForObject(baseUrl + "/product/" + productId, ProductDetail.class);
        } catch (HttpClientErrorException.NotFound e) {
            throw new ProductNotFoundException(productId);
        } catch (RestClientException e) {
            throw new ExternalServiceException("Failed to get similar IDs for product: " + productId, e);
        }
    }
}
