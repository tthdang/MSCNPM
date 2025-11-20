package com.shopgglass.product_service.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String productId;
    private String productName;
    private String brand;
    private String productColor;
    private Double productPrice;
    private Integer productStock;
    private String productImageUrl;
    private String productFrameMaterial;

    public Product() {
    }

    public Product(String productId, String productName, String brand, String productColor, Double productPrice, Integer productStock, String productImageUrl, String productFrameMaterial) {
        this.productId = productId;
        this.productName = productName;
        this.brand = brand;
        this.productColor = productColor;
        this.productPrice = productPrice;
        this.productStock = productStock;
        this.productImageUrl = productImageUrl;
        this.productFrameMaterial = productFrameMaterial;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getProductColor() {
        return productColor;
    }

    public void setProductColor(String productColor) {
        this.productColor = productColor;
    }

    public Double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(Double productPrice) {
        this.productPrice = productPrice;
    }

    public Integer getProductStock() {
        return productStock;
    }

    public void setProductStock(Integer productStock) {
        this.productStock = productStock;
    }

    public String getProductImageUrl() {
        return productImageUrl;
    }

    public void setProductImageUrl(String productImageUrl) {
        this.productImageUrl = productImageUrl;
    }

    public String getProductFrameMaterial() {
        return productFrameMaterial;
    }

    public void setProductFrameMaterial(String productFrameMaterial) {
        this.productFrameMaterial = productFrameMaterial;
    }
}
