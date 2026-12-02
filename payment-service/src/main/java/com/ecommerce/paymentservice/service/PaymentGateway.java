package com.ecommerce.paymentservice.service;

import com.ecommerce.paymentservice.paymentDTO.GatewayOrderResponse;

import java.math.BigDecimal;

public interface PaymentGateway {
    GatewayOrderResponse createOrder(String orderId, BigDecimal amount);

}
