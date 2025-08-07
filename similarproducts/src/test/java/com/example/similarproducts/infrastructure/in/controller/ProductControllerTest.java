package com.example.similarproducts.infrastructure.in.controller;

import com.example.similarproducts.applications.service.ProductService;
import com.example.similarproducts.domain.exception.ProductNotFoundException;
import com.example.similarproducts.domain.model.ProductDetail;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    ProductService productService;

    @Test
    void shouldRetrieveSimilarProducts() throws Exception {
        List<ProductDetail> mockProducts = List.of(
                new ProductDetail("1", "TV", 999.99, true)
        );

        when(productService.getSimilarProductDetails("10")).thenReturn(mockProducts);

        mockMvc.perform(get("/product/10/similar"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value("1"))
                .andExpect(jsonPath("$[0].name").value("TV"))
                .andExpect(jsonPath("$[0].price").value(999.99d))
                .andExpect(jsonPath("$[0].availability").value(true));
    }

    @Test
    void shouldReturn404WhenProductNotFound() throws Exception {
        when(productService.getSimilarProductDetails("999"))
                .thenThrow(new ProductNotFoundException("999"));

        mockMvc.perform(get("/product/999/similar"))
                .andExpect(status().isNotFound())
                .andExpect(content().string(containsString("Product not found")));
    }

    @Test
    void shouldReturn400WhenProductIdIsNegative() throws Exception {
        mockMvc.perform(get("/product/-1/similar"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Product ID must be positive"));
    }
}
