package com.shopgglass.product_service.repository;

import com.shopgglass.product_service.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, String> {

    // Tìm theo productName
    @Query("SELECT p FROM Product p WHERE LOWER(p.productName) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Product> findByProductNameContainingIgnoreCase(@Param("keyword") String keyword);

    // Tìm theo brand
    @Query("SELECT p FROM Product p WHERE LOWER(p.brand) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Product> findByBrandContainingIgnoreCase(@Param("keyword") String brand);
}
