package com.project.ecommerce_product_service;

import com.project.ecommerce_product_service.repositories.ProductRepository;
import com.project.ecommerce_product_service.repositories.projections.ProductWithTitleAndPrice;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ProductServiceApplicationTests {
	@Autowired
	private ProductRepository productRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void testCustomQuery() {
		ProductWithTitleAndPrice productWithTitleAndPrice =
				productRepository.getTitleAndPriceById(1L);
		System.out.println(productWithTitleAndPrice.getProductCost());
		System.out.println(productWithTitleAndPrice.getProductName());
	}
}
