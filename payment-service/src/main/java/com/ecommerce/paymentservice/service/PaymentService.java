package com.ecommerce.paymentservice.service;

import com.ecommerce.paymentservice.paymentDTO.PaymentResponse;
import com.ecommerce.paymentservice.paymentDTO.PaymentStatusUpdateRequest;
import com.ecommerce.paymentservice.paymentDTO.RequestPayment;

public interface PaymentService {
    PaymentResponse createPayment(RequestPayment request);
    PaymentResponse getPaymentByOrderId(String orderId);
    PaymentResponse updatePaymentStatus(Long paymentId, PaymentStatusUpdateRequest request);
}
