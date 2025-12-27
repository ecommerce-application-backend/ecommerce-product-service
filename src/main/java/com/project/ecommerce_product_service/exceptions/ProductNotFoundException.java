package com.project.ecommerce_product_service.exceptions;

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
