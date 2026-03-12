package com.lifestyle_.service;

import java.util.List;

import com.lifestyle_.dto.ProductDTO;
import com.lifestyle_.request.CreateProductRequest;

public interface ProductService {

    ProductDTO addProduct(CreateProductRequest request);

    ProductDTO getProductById(Long productId);

    List<ProductDTO> getProductsByStore(Long storeId);

}