package com.gunjan.spring.initializer.product.services.advices;

import com.gunjan.spring.initializer.product.services.dtos.CategoryNotFoundErrorDTO;
import com.gunjan.spring.initializer.product.services.dtos.ProductNotFoundErrorDTO;
import com.gunjan.spring.initializer.product.services.exceptions.InvalidCategoryException;
import com.gunjan.spring.initializer.product.services.exceptions.ProductNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
@org.springframework.web.bind.annotation.ControllerAdvice
public class ControllerAdvice {
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ProductNotFoundErrorDTO> handleProductNotFoundException(ProductNotFoundException productNotFoundException){
        //code to handle the exception
        //beatify the response
        ProductNotFoundErrorDTO errorDTO = new ProductNotFoundErrorDTO();
        errorDTO.setMessage(productNotFoundException.getMessage());
        return new ResponseEntity<>(errorDTO, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(InvalidCategoryException.class)
    public ResponseEntity<CategoryNotFoundErrorDTO> handleCategoryNotFoundException(InvalidCategoryException invalidCategoryException){
        CategoryNotFoundErrorDTO errorDTO = new CategoryNotFoundErrorDTO();
        errorDTO.setMessage(invalidCategoryException.getMessage());
        return new ResponseEntity<>(errorDTO, HttpStatus.NOT_FOUND);
    }
}
