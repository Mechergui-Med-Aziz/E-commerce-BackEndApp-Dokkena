package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Double price;
    private String image;
    private String image2;
    private String image3;

    @ManyToOne
    @JoinColumn(name = "category", referencedColumnName = "id",nullable = false)
    @JsonIgnoreProperties("products")
    private Category category;
    
    private String description;
    @Column(name = "is_featured")
    private boolean isFeatured;
    @Column(name = "is_on_sale")
    private boolean isOnSale;
    private float rating;
    @Column(name = "original_price")
    private double originalPrice;



    
}
