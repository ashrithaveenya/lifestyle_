package com.lifestyle_.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.lifestyle_.dto.ProductDTO;
import com.lifestyle_.request.CreateProductRequest;
import com.lifestyle_.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public ProductDTO addProduct(@RequestBody CreateProductRequest request) {
        return productService.addProduct(request);
    }

    @GetMapping("/{id}")
    public ProductDTO getProduct(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @GetMapping("/store/{storeId}")
    public List<ProductDTO> getStoreProducts(@PathVariable Long storeId) {
        return productService.getProductsByStore(storeId);
    }
}