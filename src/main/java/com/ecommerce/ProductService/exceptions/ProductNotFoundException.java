package com.ecommerce.ProductService.exceptions;

public class ProductNotFoundException extends Exception{
    private Long productId;
    public ProductNotFoundException(String message, Long productId) {
        super(message);
        this.productId = productId;
    }

    public Long getProductId() {
        return this.productId;
    }
}
