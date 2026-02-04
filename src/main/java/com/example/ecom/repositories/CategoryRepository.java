package com.example.ecom.repositories;

import com.example.ecom.entites.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Byte> {
    Optional<Category> findByName(String name);
}