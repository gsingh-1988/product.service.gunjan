package com.gunjan.spring.initializer.product.services.exceptions;

public class ProductNotFoundException extends Exception {
    private String message;
    public ProductNotFoundException(String message){
        super(message);
    }
}
