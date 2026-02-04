package com.example.ecom.mappers;

import com.example.ecom.dtos.product.CategoryDto;
import com.example.ecom.dtos.product.ProductDto;
import com.example.ecom.dtos.product.ProductRequest;
import com.example.ecom.entites.Category;
import com.example.ecom.entites.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public ProductDto toDto(Product product) {
        ProductDto dto = new ProductDto();

        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setDescription(product.getDescription());

        if (product.getCategory() != null) {
            CategoryDto catDto = new CategoryDto();
            catDto.setId(product.getCategory().getId());
            catDto.setName(product.getCategory().getName());
            dto.setCategory(catDto);
        }

        return dto;
    }

    public Product toEntity(ProductRequest dto, Category category) {
        Product product = new Product();

        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setDescription(dto.getDescription());
        product.setCategory(category);

        return product;
    }

    public Product toProduct(Product entity, ProductRequest dto, Category category) {

        entity.setName(dto.getName());
        entity.setPrice(dto.getPrice());
        entity.setDescription(dto.getDescription());
        entity.setCategory(category);

        return entity;
    }
}
