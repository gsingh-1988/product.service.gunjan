package com.gunjan.spring.initializer.product.services.exceptions;

public class InvalidCategoryException extends Exception{
    public InvalidCategoryException(String message){
        super(message);
    }
}
