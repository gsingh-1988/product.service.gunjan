package com.gunjan.spring.initializer.product.services.service;

import com.gunjan.spring.initializer.product.services.exceptions.InvalidCategoryException;
import com.gunjan.spring.initializer.product.services.exceptions.ProductNotFoundException;
import com.gunjan.spring.initializer.product.services.model.Category;
import com.gunjan.spring.initializer.product.services.model.Product;
import com.gunjan.spring.initializer.product.services.repositories.CategoryRepository;
import com.gunjan.spring.initializer.product.services.repositories.ProductRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service("selfProductService")
@Primary
public class SelfProductService implements ProductService {
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    public SelfProductService(ProductRepository productRepository,
                              CategoryRepository categoryRepository) throws ProductNotFoundException {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }


    @Override
    public Product getSingleProduct(Long id) throws ProductNotFoundException {

        System.out.println("Calling getSingleProduct API.");

        Optional<Product> optionalProduct = productRepository.findById(id);

        if (optionalProduct.isEmpty()) {
            throw new ProductNotFoundException("Product with id " + id + " not found");
        }

        return optionalProduct.get();
    }

    @Override
    public Product createProduct(String title,
                                 String description,
                                 double price,
                                 Category category,
                                 String image) throws InvalidCategoryException {
        Product p = new Product();
        p.setTitle(title);
        p.setDescription(description);
        p.setPrice(price);
        p.setImage(image);

        //first we should save the category
        if (category.getId() != null) {
            Optional<Category> categoryOptional = categoryRepository.findById(category.getId());

            if (categoryOptional.isEmpty()) {
                throw new InvalidCategoryException("Categroy not found with id " + category.getId());
            }
            p.setCategory(categoryOptional.get());
        } else {
            Optional<Category> categoryOptional = categoryRepository.findByName(category.getName());

            if (categoryOptional.isPresent()) {
                p.setCategory(categoryOptional.get());
            } else {
                Category c = new Category();
                c.setName(category.getName());
                c = categoryRepository.save(c);

                p.setCategory(c);
            }
        }

        return productRepository.save(p);

     /* 1. This categoryName already exists in the db
        Fetch the category from the db
        2. This categoryName does not exist in the db
          Create a new category with this name in the db */
     /*
        Optional<Category> category1 = categoryRepository.findByName(category.getName());
        if(category1.isEmpty()) {
            //category does not exist
            Category newCategory = new Category();
            newCategory.setName(category.getName());
            Category savedCategory = categoryRepository.save(newCategory);
            p.setCategory(savedCategory);
        }else{
            //category exists
            p.setCategory(category);
        }
        return productRepository.save(p);
    }*/
    }
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    @Override
    public void deleteProduct(Long id) {
        return;
    }

    public Page<Product> getProductsByTitle(String title, int pageNumber, int pageSize){
      /*
        Page Size = 10
        Page Number = 7
        Limit = 10
        Offset = 61 (10 * 6 + 1)
       */
    Sort sort = Sort.by(Sort.Direction.ASC, "price")
                .and(Sort.by(Sort.Direction.ASC,"title"))
                .and(Sort.by(Sort.Direction.ASC,"id"));
        PageRequest pageRequest = PageRequest.of(pageNumber,pageSize,sort);
        return productRepository.findByTitleContainsIgnoreCase(title, pageRequest);
    }
}