package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Category;

public interface CategoryRepository extends JpaRepository <Category, Long> {

    Optional<Category> findByName(String name);
    Optional<Category> findById(Long id);
    
}
