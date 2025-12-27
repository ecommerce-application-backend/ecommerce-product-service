package com.project.ecommerce_product_service.repositories;

import com.project.ecommerce_product_service.models.Product;
import com.project.ecommerce_product_service.repositories.projections.ProductWithTitleAndPrice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("select p.title as productName, p.price as productCost from products p where p.id = :id")
    ProductWithTitleAndPrice getTitleAndPriceById(@Param("id") Long productId);
}
