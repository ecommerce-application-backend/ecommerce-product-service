package com.ecommerce.ProductService.repositories.projections;

public interface ProductWithTitleAndPrice {
    String getProductName();

    Double getProductCost();
}
