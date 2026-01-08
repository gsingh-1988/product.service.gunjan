package com.gunjan.spring.initializer.product.services.service;

import com.gunjan.spring.initializer.product.services.exceptions.InvalidCategoryException;
import com.gunjan.spring.initializer.product.services.exceptions.ProductNotFoundException;
import com.gunjan.spring.initializer.product.services.model.Category;
import com.gunjan.spring.initializer.product.services.model.Product;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {
    Product getSingleProduct(Long id) throws ProductNotFoundException;
    Product createProduct(String title,
                          String description,
                          double price,
                          Category category,
                          String image) throws InvalidCategoryException;


    List<Product> getAllProducts();

    void deleteProduct(Long id);

    Page<Product> getProductsByTitle(String title, int pageNumber, int pageSize);
}