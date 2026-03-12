package com.lifestyle_.service.impl;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.lifestyle_.dto.PaymentDTO;
import com.lifestyle_.request.PaymentRequest;
import com.lifestyle_.service.PaymentService;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Value("${razorpay.key}")
    private String razorpayKey;

    @Value("${razorpay.secret}")
    private String razorpaySecret;

    @Override
    public PaymentDTO createPayment(PaymentRequest request) {

        try {

            RazorpayClient razorpay = new RazorpayClient(razorpayKey, razorpaySecret);

            JSONObject orderRequest = new JSONObject();

            // Razorpay amount must be in paise
            int amountInPaise = (int) (request.getAmount() * 100);

            orderRequest.put("amount", amountInPaise);
            orderRequest.put("currency", "INR");
            orderRequest.put("receipt", "order_" + request.getOrderId());

            Order order = razorpay.orders.create(orderRequest);

            PaymentDTO dto = new PaymentDTO();
            dto.setOrderId(request.getOrderId());
            dto.setRazorpayOrderId(order.get("id"));
            dto.setPaymentStatus("CREATED");

            return dto;

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Payment creation failed");
        }
    }
}