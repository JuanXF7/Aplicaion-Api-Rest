package com.epw.aplicacionapirest.service;

import com.epw.aplicacionapirest.dto.CreateProductRequest;
import com.epw.aplicacionapirest.dto.UpdateProductRequest;
import com.epw.aplicacionapirest.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    ProductResponse createProduct(CreateProductRequest request);

    ProductResponse getProductById(Long id);

    List<ProductResponse> getAllProducts();

    ProductResponse updateProduct(Long id, UpdateProductRequest request);

    void deleteProduct(Long id);
}