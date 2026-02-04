package com.example.ecom.services.impl;

import com.example.ecom.dtos.product.ProductDto;
import com.example.ecom.dtos.product.ProductRequest;
import com.example.ecom.repositories.CategoryRepository;
import com.example.ecom.mappers.ProductMapper;
import com.example.ecom.repositories.ProductRepository;
import com.example.ecom.services.ProductService;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository  productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper mapper;

    @Override
    public List<ProductDto> getAllProducts(String category) {
        if (category == null || category.isEmpty()) {
            return productRepository.findAll()
                    .stream()
                    .map(mapper::toDto)
                    .toList();
        }

        var cat = categoryRepository.findByName(category).orElse(null);
        return productRepository.findByCategoryWithJoin(cat)
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public ProductDto getProductById(long id) {
        var product = productRepository.findById(id).orElse(null);
        if (product == null) {
            return null;
        }
        return mapper.toDto(product);
    }

    @Override
    public ProductDto createProduct(ProductRequest productDto) {
        var categoryId = productDto.getCategoryId();
        var category = categoryRepository.findById(categoryId).orElse(null);
        if (category == null) {
            throw new EntityNotFoundException("Category Not Found");
        }

        var product  = mapper.toEntity(productDto, category);

        productRepository.save(product);

        return mapper.toDto(product);
    }

    @Override
    public ProductDto updateProduct(ProductRequest productDto, long id) {

        var categoryId = productDto.getCategoryId();
        var category = categoryRepository.findById(categoryId).orElse(null);
        if (category == null) {
            throw new EntityNotFoundException("Category Not Found");
        }

        var exsitingProduct = productRepository.findById(id).orElse(null);
        if (exsitingProduct == null) {
            throw new EntityNotFoundException("Product Not Found");
        }

        var product = mapper.toProduct(exsitingProduct, productDto, category);

        productRepository.save(product);

        return mapper.toDto(product);
    }

    @Override
    public void deleteProductById(long id) {
        var product = productRepository.findById(id).orElse(null);

        if (product == null) {
            throw new EntityNotFoundException("Product Not Found");
        }
        productRepository.delete(product);
    }
}
