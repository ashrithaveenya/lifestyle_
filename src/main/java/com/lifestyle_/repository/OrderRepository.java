package com.lifestyle_.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lifestyle_.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser_UserId(Long userId);

}