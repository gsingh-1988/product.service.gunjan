package com.gunjan.spring.initializer.product.services.service;

import com.gunjan.spring.initializer.product.services.dtos.FakeStoreProductDTO;
import com.gunjan.spring.initializer.product.services.exceptions.ProductNotFoundException;
import com.gunjan.spring.initializer.product.services.model.Category;
import com.gunjan.spring.initializer.product.services.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service("fakestoreprodservice")
@Primary
public class FakestoreProductService implements ProductService {
    //To call external APIS, we can use something known as a Rest Template
    @Autowired
    private RestTemplate restTemplate;

    public Product getSingleProduct(Long id) throws ProductNotFoundException{
    FakeStoreProductDTO response = restTemplate.getForObject(
            "https://fakestoreapi.com/products/" + id,
            FakeStoreProductDTO .class);
    if(response == null){
        //Isn't null response an exception / unexpected
        //Should we throw an exception here
        //Should we handle this exception in some sort
        throw new ProductNotFoundException("Product with id " + id + " not found");
    }
    Product product = response.toProduct();
    return product;
    }
    public Product createProduct(String title, String description, double price, Category category, String image) {
        FakeStoreProductDTO fakeStoreProductDTO = new FakeStoreProductDTO();
        fakeStoreProductDTO.setTitle(title);
        fakeStoreProductDTO.setDescription(description);
        fakeStoreProductDTO.setPrice(price);
        fakeStoreProductDTO.setCategory(category.getName());
        fakeStoreProductDTO.setImage(image);

        FakeStoreProductDTO fakeStoreProductDTO1 = restTemplate.postForObject(
               "https://fakestoreapi.com/products",
               fakeStoreProductDTO,
               FakeStoreProductDTO.class
       );
        return fakeStoreProductDTO1.toProduct();
    }
    public List<Product> getAllProducts(){
        FakeStoreProductDTO[] fakeStoreProductDTOS = restTemplate.getForObject(
                "https://fakestoreapi.com/products",
                FakeStoreProductDTO[].class
        );
        List<Product> products = new ArrayList<>();
        Product product;
        for(FakeStoreProductDTO fakeStoreProductDTO : fakeStoreProductDTOS){
            product= fakeStoreProductDTO.toProduct();
            products.add(product);
        }
        return products;


    }

    @Override
    public void deleteProduct(Long id) {
        return;
    }

    @Override
    public Page<Product> getProductsByTitle(String title, int pageNumber, int pageSize) {
        return null;
    }
}
