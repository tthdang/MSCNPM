package com.shopgglass.product_service.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class ProductCreationRequest {
    @NotBlank(message = "Thiếu tên sản phẩm")
    private String productName;

    @NotBlank(message = "Thiếu tên thương hiệu")
    private String brand;

    @NotBlank(message = "Thiếu giá")
    @Positive(message = "Giá phải lớn hơn 0")
    private BigDecimal productPrice;

    @NotNull(message = "Thiếu số lượng")
    @Min(0)
    private Integer productStock;

    private String productColor;

    private String productImageUrl;
    private String productFrameMaterial;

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

    public BigDecimal getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(BigDecimal productPrice) {
        this.productPrice = productPrice;
    }

    public Integer getProductStock() {
        return productStock;
    }

    public void setProductStock(Integer productStock) {
        this.productStock = productStock;
    }

    public String getProductColor() {
        return productColor;
    }

    public void setProductColor(String productColor) {
        this.productColor = productColor;
    }

    public String getProductImageUrl() {
        return productImageUrl;
    }

    public void setProductImageUrl(String pproductImageUrl) {
        this.productImageUrl = pproductImageUrl;
    }

    public String getProductFrameMaterial() {
        return productFrameMaterial;
    }

    public void setProductFrameMaterial(String productFrameMaterial) {
        this.productFrameMaterial = productFrameMaterial;
    }
}
