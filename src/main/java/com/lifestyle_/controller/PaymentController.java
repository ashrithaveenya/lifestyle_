package com.lifestyle_.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.lifestyle_.dto.PaymentDTO;
import com.lifestyle_.request.PaymentRequest;
import com.lifestyle_.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public PaymentDTO createPayment(@RequestBody PaymentRequest request) {
        return paymentService.createPayment(request);
    }

}