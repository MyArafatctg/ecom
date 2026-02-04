package com.example.ecom.services;

import com.example.ecom.dtos.product.ProductDto;
import com.example.ecom.dtos.product.ProductRequest;

import java.util.List;

public interface ProductService {
    List<ProductDto> getAllProducts(String category);
    ProductDto getProductById(long id);
    ProductDto createProduct(ProductRequest productDto);
    ProductDto updateProduct(ProductRequest productDto , long id);
    void deleteProductById(long id);
}
