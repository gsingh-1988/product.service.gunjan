package com.gunjan.spring.initializer.product.services.dtos;

import com.gunjan.spring.initializer.product.services.model.Category;
import lombok.Getter;
import lombok.Setter;
@Setter
@Getter
public class ProductRequestDTO {
    private String title;
    private String description;
    private String image;
    private Category category;
    private double price;
}
