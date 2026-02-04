package com.example.ecom.controllers;

import com.example.ecom.dtos.product.ProductDto;
import com.example.ecom.dtos.product.ProductRequest;
import com.example.ecom.dtos.servicesResponse.ApiResponse;
import com.example.ecom.services.ProductService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
@AllArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductDto>> getAllProducts(
            @RequestParam(value = "category", defaultValue = "") String category
    ) {
        return ResponseEntity.ok(productService.getAllProducts(category));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(
            @PathVariable("id") long id
    ) {
        var product = productService.getProductById(id);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product);
    }

    @PostMapping
    public ResponseEntity<?> createProduct(
            @Valid @RequestBody ProductRequest request
    ) {
        var product = productService.createProduct(request);
        ApiResponse<ProductDto> apiResponse = new ApiResponse<>();
        apiResponse.setData(product);
        apiResponse.setStatusCode(HttpStatus.CREATED.value());
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(
            @Valid @RequestBody ProductRequest request,
            @PathVariable("id")  long id
    ){
        var productDto = productService.updateProduct(request,id);

        ApiResponse<ProductDto> apiResponse = new ApiResponse<>();
        apiResponse.setData(productDto);
        apiResponse.setStatusCode(HttpStatus.CREATED.value());

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(
            @PathVariable("id")  long id
    ){
        productService.deleteProductById(id);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Product Deleted successfully");

        ApiResponse<Map<String, Object>> apiResponse = new ApiResponse<>();
        apiResponse.setData(response);
        apiResponse.setStatusCode(HttpStatus.NO_CONTENT.value());

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(apiResponse);
    }
}
