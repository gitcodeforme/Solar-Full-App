package com.shreesolar.controller;

import com.shreesolar.entity.Product;
import com.shreesolar.service.ProductService;
// import com.shreesolar.util.ApiEndpoints;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping( "/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/create") // or ApiEndpoints.CREATE_PRODUCT
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        return ResponseEntity.ok(productService.createProduct(product));
    }

    @GetMapping("/list") // or ApiEndpoints.LIST_PRODUCTS
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/{id}") // or ApiEndpoints.PRODUCT_BY_ID
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return ResponseEntity.of(productService.getProductById(id));
    }

    @PatchMapping("/update/{id}") // or ApiEndpoints.UPDATE_PRODUCT
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        return ResponseEntity.ok(productService.updateProduct(product));
    }

    @DeleteMapping("/delete/{id}") // or ApiEndpoints.DELETE_PRODUCT
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok().build();
    }
}
