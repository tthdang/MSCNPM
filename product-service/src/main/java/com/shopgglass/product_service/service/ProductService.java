package com.shopgglass.product_service.service;

import com.shopgglass.product_service.dto.request.ProductCreationRequest;
import com.shopgglass.product_service.entity.Product;
import com.shopgglass.product_service.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    //Thêm sản phẩm
    public Product createProduct(ProductCreationRequest request){
        Product product = new Product();

        product.setBrand(request.getBrand());
        product.setProductName(request.getProductName());
        product.setProductColor(request.getProductColor());
        product.setProductPrice(request.getProductPrice().doubleValue());
        product.setProductStock(request.getProductStock());
        product.setProductImageUrl(request.getProductImageUrl());
        product.setProductFrameMaterial(request.getProductFrameMaterial());

        return  productRepository.save(product);
    }
    //Lấy tất cả
    public List<Product> getAll() {
        return productRepository.findAll();
    }
    // Lấy sản phẩm theo ID
    public Product getById(String productId) {
        return productRepository.findById(productId).orElse(null);
    }


    public List<Product> search(String productName, String brand) {
        if (productName != null && !productName.isBlank()) {
            return productRepository.findByProductNameContainingIgnoreCase(productName);
        }
        if (brand != null && !brand.isBlank()) {
            return productRepository.findByBrandContainingIgnoreCase(brand);
        }
        return productRepository.findAll();
    }
}
