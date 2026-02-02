package com.training.ecommerce.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.training.ecommerce.exception.ProductNotFoundException;
import com.training.ecommerce.model.Product;

@Service
public class ProductService {
    
    List<Product> products = new ArrayList<>();

    public ProductService(){
        products.add(new Product(1, "Laptop", 75000.0));
        products.add(new Product(2, "Mobile", 35000.0));
        products.add(new Product(3, "Headphones", 1500.0));
    }

     public List<Product> getAllProducts()
    {
        return products;
    }


    public Product getProductById(@PathVariable Integer id){
        for (Product product : products){
            if (product.getId() == id){
                return product;
            }
        }
        throw new ProductNotFoundException("Product not found with id: " + id);
    }

    public Product createProduct(@RequestBody Product product){
        products.add(product);
        return product;
    }

     public Product updateProduct(@PathVariable Integer id, @RequestBody Product updatedProduct){
        for (Product product : products){
            if(product.getId() == id){
                product.setName(updatedProduct.getName());
                product.setPrice(updatedProduct.getPrice());
                return product;
            }
        }
        throw new ProductNotFoundException("Product not found with id: " + id);
    }

    public Product deleteProduct(@PathVariable Integer id){
        for (Product product : products){
            if(product.getId() == id){
                products.remove(product);
                return product;
            }
        }
        throw new ProductNotFoundException("Product not found with id: " + id);
    }

     public Product patchProduct(@PathVariable Integer id, @RequestBody Product patchedProduct){
        for (Product product: products){
            if (product.getId() == id){
             if (patchedProduct.getName() != null){
                product.setName(patchedProduct.getName());
             }   
             if (patchedProduct.getPrice() != null){
                product.setPrice(patchedProduct.getPrice());
             }
             return product;
            }

        }
        throw new ProductNotFoundException("Product not found with id: " + id);
    }
}