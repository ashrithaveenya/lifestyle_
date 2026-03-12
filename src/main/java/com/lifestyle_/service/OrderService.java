package com.lifestyle_.service;

import java.util.List;

import com.lifestyle_.dto.OrderDTO;
import com.lifestyle_.request.CreateOrderRequest;

public interface OrderService {

    OrderDTO createOrder(CreateOrderRequest request);

    OrderDTO getOrderById(Long orderId);

    List<OrderDTO> getOrdersByUser(Long userId);

}