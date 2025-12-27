package com.ecommerce.ProductService.repositories;

import com.ecommerce.ProductService.models.Product;
import com.ecommerce.ProductService.repositories.projections.ProductWithTitleAndPrice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("select p.title as productName, p.price as productCost from products p where p.id = :id")
    ProductWithTitleAndPrice getTitleAndPriceById(@Param("id") Long productId);
}
