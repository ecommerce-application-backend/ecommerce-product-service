package com.ecommerce.ProductService.services;

import com.ecommerce.ProductService.exceptions.ProductNotFoundException;
import com.ecommerce.ProductService.models.Product;

import java.util.List;

public interface ProductService {
    Product getSingleProduct(Long id) throws ProductNotFoundException;
    List<Product> getAllProducts();
    Product createProduct(Product product);
    void deleteProduct(Long id);
    Product updateProduct(Long id);

    Product replaceProduct(Long id);
}
