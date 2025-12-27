package com.project.ecommerce_product_service.services;

import com.project.ecommerce_product_service.exceptions.ProductNotFoundException;
import com.project.ecommerce_product_service.models.Category;
import com.project.ecommerce_product_service.models.Product;
import com.project.ecommerce_product_service.repositories.CategoryRepository;
import com.project.ecommerce_product_service.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service(value = "selfProductService")
public class SelfProductService implements ProductService{
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    public SelfProductService(ProductRepository productRepository,
                              CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }
    @Override
    public Product getSingleProduct(Long id) throws ProductNotFoundException {
        Optional<Product> optionalProduct = productRepository.findById(id);

        if (optionalProduct.isEmpty()) {
            throw new ProductNotFoundException("Product with following id is not found", id);
        }

        return optionalProduct.get();
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product createProduct(Product product) {
        /*
        If category id is NULL, it means the category doesn't exist in the DB, therefore,
        we need to create the new category in the DB, and then create new product
         */
        if (product.getCategory() != null) {
            if (product.getCategory().getId() == null) {
                Category category = product.getCategory();

                /*
                 If category with that value already exists in DB, we don't need to
                 create a new category
                 */
                String categoryValue = category.getValue();
                Optional<Category> categoryFromDB = categoryRepository.findByValue(categoryValue);
                if (categoryFromDB.isEmpty()) {
                    // We need to create a new category in DB
                    category = categoryRepository.save(category);
                } else {
                    category.setId(categoryFromDB.get().getId());
                }

                product.setCategory(category);
            }
        } else {
            throw new RuntimeException("Category can't be empty while creating new product");
        }

        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long id) {

    }

    @Override
    public Product updateProduct(Long id) {
        return null;
    }

    @Override
    public Product replaceProduct(Long id) {
        return null;
    }
}
