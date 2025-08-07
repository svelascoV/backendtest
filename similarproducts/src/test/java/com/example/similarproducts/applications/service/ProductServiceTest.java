package com.example.similarproducts.applications.service;

import com.example.similarproducts.domain.exception.ExternalServiceException;
import com.example.similarproducts.domain.exception.ProductNotFoundException;
import com.example.similarproducts.domain.model.ProductDetail;
import com.example.similarproducts.domain.port.ProductApiPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestClientException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    ProductApiPort productApiPort;

    @InjectMocks
    ProductService productService;

    @Test
    void returnSimilarProductTest() {
        when(productApiPort.getSimilarProductIds("10")).thenReturn(List.of("2", "3"));
        when(productApiPort.getProductById("2")).thenReturn(new ProductDetail("2", "Phone", 500, true));
        when(productApiPort.getProductById("3")).thenReturn(new ProductDetail("3", "Laptop", 1200, true));

        List<ProductDetail> result = productService.getSimilarProductDetails("10");

        assertEquals(2, result.size());
        assertEquals("2", result.getFirst().id());
        assertEquals("Phone", result.getFirst().name());
        assertEquals(500, result.getFirst().price());
        assertTrue(result.getFirst().availability());
    }

    @Test
    void shouldReturnProductNotFoundExceptionTest() {
        //Given
        String productId = "10";
        String similarProductId1 = "2", similarProductId2 = "3";
        when(productApiPort.getSimilarProductIds(productId)).thenReturn(List.of(similarProductId1, similarProductId2));
        Mockito.doThrow(new ProductNotFoundException(similarProductId1)).when(productApiPort).getProductById(similarProductId1);
        // When / Then
        assertThrows(ProductNotFoundException.class, () -> {
            productService.getSimilarProductDetails(productId);
        });
    }

    @Test
    void shouldThrowExternalServiceException_WhenClientFails() {
        // Given
        String productId = "10";
        Mockito.doThrow(new ExternalServiceException(productId, new RestClientException("server failure"))).when(productApiPort).getSimilarProductIds(productId);

        // When / Then
        assertThrows(ExternalServiceException.class, () -> {
            productService.getSimilarProductDetails(productId);
        });
    }

}
