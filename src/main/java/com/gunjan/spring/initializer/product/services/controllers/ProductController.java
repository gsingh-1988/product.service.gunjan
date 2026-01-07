package com.gunjan.spring.initializer.product.services.controllers;

import com.gunjan.spring.initializer.product.services.dtos.ProductRequestDTO;
import com.gunjan.spring.initializer.product.services.exceptions.InvalidCategoryException;
import com.gunjan.spring.initializer.product.services.exceptions.ProductNotFoundException;
import com.gunjan.spring.initializer.product.services.model.Product;
import com.gunjan.spring.initializer.product.services.service.ProductService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProductController {
    private ProductService productService;
    public ProductController(@Qualifier("selfProductService") ProductService productService){
        this.productService = productService;
    }
    // This is the class which is the entry point for all the requests related to products
    /*
    Get product details - 1
    Get all products - 2
    Create product -3
    update product
    delete product
     */
    @GetMapping("/products/{id}")
    ResponseEntity<Product> getSingleProduct(@PathVariable("id") Long id) throws ProductNotFoundException {
        // call the service layer
        Product product = productService.getSingleProduct(id); // @17632
        if(product == null){
            throw new ProductNotFoundException("Product with id " + id + " not found");
        }
        return new ResponseEntity<>(product, HttpStatus.OK);
    }
    @PostMapping("/products")
    Product createProduct(@RequestBody ProductRequestDTO productRequestDTO) throws InvalidCategoryException {
        /*
        run some validations before calling the service
         */
        return productService.createProduct(
                productRequestDTO.getTitle(),
                productRequestDTO.getDescription(),
                productRequestDTO.getPrice(),
                productRequestDTO.getCategory(),
                productRequestDTO.getImage()
        );
    }

}
