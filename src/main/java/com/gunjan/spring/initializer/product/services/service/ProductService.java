package com.gunjan.spring.initializer.product.services.service;

import com.gunjan.spring.initializer.product.services.exceptions.InvalidCategoryException;
import com.gunjan.spring.initializer.product.services.exceptions.ProductNotFoundException;
import com.gunjan.spring.initializer.product.services.model.Category;
import com.gunjan.spring.initializer.product.services.model.Product;

public interface ProductService {
    Product getSingleProduct(Long id) throws ProductNotFoundException;
    Product createProduct(String title,
                          String description,
                          double price,
                          Category category,
                          String image) throws InvalidCategoryException;


}