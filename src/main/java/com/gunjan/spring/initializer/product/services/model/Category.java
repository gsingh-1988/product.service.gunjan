package com.gunjan.spring.initializer.product.services.model;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class Category extends BaseModel{
    private String name;
    private Long id;

    //    @OneToMany(mappedBy = "category", cascade = CascadeType.REMOVE)
    //    private List<Product> products;

}
