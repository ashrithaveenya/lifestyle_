package com.lifestyle_.service;

import com.lifestyle_.dto.PaymentDTO;
import com.lifestyle_.request.PaymentRequest;

public interface PaymentService {

    PaymentDTO createPayment(PaymentRequest request);

}