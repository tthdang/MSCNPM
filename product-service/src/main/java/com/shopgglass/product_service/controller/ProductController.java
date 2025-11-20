package com.shopgglass.product_service.controller;

import com.shopgglass.product_service.dto.request.ProductCreationRequest;
import com.shopgglass.product_service.entity.Product;
import com.shopgglass.product_service.repository.ProductRepository;
import com.shopgglass.product_service.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    //Tao sản phẩm mới
    @PostMapping("/createProduct")
    public Product createProduct(@RequestBody ProductCreationRequest request){
        return productService.createProduct(request);
    }

    //
//    @PostMapping
//    public ResponseEntity<Product> create(@Valid @RequestBody ProductCreationRequest request) {
//        Product product = productService.createProduct(request);
//        return ResponseEntity
//                .created(URI.create("/api/products/" + product.getProductId()))
//                .body(product);
//    }

    //Lấy tất cả sản phẩm
    @GetMapping("/getProducts")
    public List<Product> getAll() {
        return productService.getAll(); // bạn sẽ thêm method này trong service sau
    }

    //Lấy sản phẩm theo ID
    @GetMapping("/{productId}")
    public Product getById(@PathVariable String productId) {
        return productService.getById(productId);
    }

//    Tìm sản phẩm theo tên or brand
    @GetMapping("/search")
    public List<Product> search(
            @RequestParam(required = false) String productName,
            @RequestParam(required = false) String brand) {
        return productService.search(productName, brand);
    }
}
