package com.project.ecommerce_product_service.services;

import com.project.ecommerce_product_service.exceptions.ProductNotFoundException;
import com.project.ecommerce_product_service.models.Product;

import java.util.List;

public interface ProductService {
    Product getSingleProduct(Long id) throws ProductNotFoundException;
    List<Product> getAllProducts();
    Product createProduct(Product product);
    void deleteProduct(Long id);
    Product updateProduct(Long id);

    Product replaceProduct(Long id);
}
