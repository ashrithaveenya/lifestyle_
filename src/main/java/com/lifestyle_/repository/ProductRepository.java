package com.lifestyle_.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lifestyle_.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByStore_StoreId(Long storeId);

}