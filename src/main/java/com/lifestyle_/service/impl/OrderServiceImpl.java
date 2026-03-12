package com.lifestyle_.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lifestyle_.dto.OrderDTO;
import com.lifestyle_.entity.Order;
import com.lifestyle_.entity.Product;
import com.lifestyle_.entity.User;
import com.lifestyle_.entity.OrderStatus;
import com.lifestyle_.repository.OrderRepository;
import com.lifestyle_.repository.ProductRepository;
import com.lifestyle_.repository.UserRepository;
import com.lifestyle_.request.CreateOrderRequest;
import com.lifestyle_.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public OrderDTO createOrder(CreateOrderRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Order order = new Order();

        order.setUser(user);
        order.setProduct(product);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING_PAYMENT);

        order.setTotalAmount(product.getPrice());

        // example advance = 20%
        BigDecimal advance = product.getPrice().multiply(new BigDecimal("0.2"));
        order.setAdvanceAmount(advance);

        order.setCreatedAt(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());

        Order savedOrder = orderRepository.save(order);

        OrderDTO dto = new OrderDTO();

        dto.setOrderId(savedOrder.getOrderId());
        dto.setUserId(user.getUserId());
        dto.setProductId(product.getProductId());
        dto.setProductName(product.getProductName());
        dto.setStoreName(product.getStore().getStoreName());
        dto.setOrderDate(savedOrder.getOrderDate());
        dto.setStatus(savedOrder.getStatus().toString());
        dto.setAdvanceAmount(savedOrder.getAdvanceAmount());
        dto.setTotalAmount(savedOrder.getTotalAmount());

        return dto;
    }

    @Override
    public OrderDTO getOrderById(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        OrderDTO dto = new OrderDTO();

        dto.setOrderId(order.getOrderId());
        dto.setUserId(order.getUser().getUserId());
        dto.setProductId(order.getProduct().getProductId());
        dto.setProductName(order.getProduct().getProductName());
        dto.setStoreName(order.getProduct().getStore().getStoreName());
        dto.setOrderDate(order.getOrderDate());
        dto.setStatus(order.getStatus().toString());
        dto.setAdvanceAmount(order.getAdvanceAmount());
        dto.setTotalAmount(order.getTotalAmount());

        return dto;
    }

    @Override
    public List<OrderDTO> getOrdersByUser(Long userId) {

        List<Order> orders = orderRepository.findByUser_UserId(userId);

        return orders.stream().map(order -> {

            OrderDTO dto = new OrderDTO();

            dto.setOrderId(order.getOrderId());
            dto.setUserId(order.getUser().getUserId());
            dto.setProductId(order.getProduct().getProductId());
            dto.setProductName(order.getProduct().getProductName());
            dto.setStoreName(order.getProduct().getStore().getStoreName());
            dto.setOrderDate(order.getOrderDate());
            dto.setStatus(order.getStatus().toString());
            dto.setAdvanceAmount(order.getAdvanceAmount());
            dto.setTotalAmount(order.getTotalAmount());

            return dto;

        }).collect(Collectors.toList());
    }
}