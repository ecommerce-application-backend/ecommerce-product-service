package com.ecommerce.ProductService.services;

import com.ecommerce.ProductService.dtos.FakeStoreProductDto;
import com.ecommerce.ProductService.exceptions.ProductNotFoundException;
import com.ecommerce.ProductService.models.Category;
import com.ecommerce.ProductService.models.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service(value = "fakeStoreProductService")
public class FakeStoreProductService implements ProductService{
    private RestTemplate restTemplate;
    public FakeStoreProductService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public Product getSingleProduct(Long productId) throws ProductNotFoundException {
        FakeStoreProductDto fakeStoreProductDto =
                restTemplate.getForObject("https://fakestoreapi.com/products/" + productId, FakeStoreProductDto.class);

        throw new ProductNotFoundException("Product not found for the given id", productId);

//        return convertFakeStoreProductDtoToProduct(fakeStoreProductDto);
    }

    @Override
    public List<Product> getAllProducts(){
        List<Product> products = new ArrayList<>();

        /* Type Erasure - List<List<FakeStoreProductDto> contains Generics and Generics are not available at run-time

        List<FakeStoreProductDto> fakeStoreProductDtoList =
                restTemplate.getForObject("https://fakestoreapi.com/products", List<FakeStoreProductDto>.class);
        */

        // Note: We're using Array as it doesn't contain Generics
        FakeStoreProductDto[] fakeStoreProductDtoList =
                restTemplate.getForObject("https://fakestoreapi.com/products", FakeStoreProductDto[].class);
        Arrays.stream(fakeStoreProductDtoList)
                .forEach(fakeStoreProductDto -> products.add(convertFakeStoreProductDtoToProduct(fakeStoreProductDto)));
        return products;

    }

    @Override
    public Product createProduct(Product product) {
        return null;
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

    private Product convertFakeStoreProductDtoToProduct(FakeStoreProductDto fakeStoreProductDto) {
        Product product = new Product();
        product.setTitle(fakeStoreProductDto.getTitle());
        product.setPrice(fakeStoreProductDto.getPrice());
        product.setImage(fakeStoreProductDto.getImage());
        product.setDescription(fakeStoreProductDto.getDescription());
        product.setId(fakeStoreProductDto.getId());
        product.setCategory(new Category());
        product.getCategory().setValue(fakeStoreProductDto.getCategory());
        return product;
    }
}
