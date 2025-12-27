package com.project.ecommerce_product_service.repositories.projections;

public interface ProductWithTitleAndPrice {
    String getProductName();

    Double getProductCost();
}
