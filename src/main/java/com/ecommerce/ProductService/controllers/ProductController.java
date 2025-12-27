package com.ecommerce.ProductService.controllers;

import com.ecommerce.ProductService.exceptions.ProductNotFoundException;
import com.ecommerce.ProductService.models.Product;
import com.ecommerce.ProductService.services.ProductService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private ProductService productService;

    public ProductController(@Qualifier("selfProductService") ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{product_id}")
    public ResponseEntity<Product> getSingleProduct(@PathVariable("product_id") Long id) throws ProductNotFoundException{
//        try {
//            return new ResponseEntity<>(
//                    productService.getSingleProduct(),
//                    HttpStatus.OK
//            );
//        } catch (ProductNotFoundException exception) {
//            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//        }

        return new ResponseEntity<>(
                productService.getSingleProduct(id),
                HttpStatus.OK
        );
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return new ResponseEntity<>(
                productService.getAllProducts(),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product createdProduct = productService.createProduct(product);
        return new ResponseEntity<>(
                createdProduct,
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable("id") Long id) {

    }

    @PutMapping("/{id}")
    public Product replaceProduct(@PathVariable("id") Long id) {
        return new Product();
    }

    @PatchMapping("/{id}")
    public Product updateProduct(@PathVariable("id") Long id) {
        return new Product();
    }
}
