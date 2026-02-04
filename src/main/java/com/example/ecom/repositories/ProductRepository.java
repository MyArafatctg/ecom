package com.example.ecom.repositories;

import com.example.ecom.entites.Category;
import com.example.ecom.entites.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("SELECT p FROM Product p JOIN FETCH p.category WHERE p.category = :category")
    List<Product> findByCategoryWithJoin(@Param("category") Category category);
}