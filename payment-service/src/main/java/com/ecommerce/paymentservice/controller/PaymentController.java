package com.ecommerce.paymentservice.controller;

import com.ecommerce.paymentservice.paymentDTO.PaymentResponse;
import com.ecommerce.paymentservice.paymentDTO.PaymentStatusUpdateRequest;
import com.ecommerce.paymentservice.paymentDTO.RequestPayment;
import com.ecommerce.paymentservice.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<PaymentResponse> createPayment(@RequestBody @Valid RequestPayment requestPayment)
    {
        PaymentResponse paymentResponse=paymentService.createPayment(requestPayment);
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentResponse);
    }
    @GetMapping("/order/{orderId}")
    public ResponseEntity<PaymentResponse> getByOrderId(@PathVariable String orderId)
    {
        PaymentResponse paymentResponse=paymentService.getPaymentByOrderId(orderId);
        return ResponseEntity.status(HttpStatus.FOUND).body(paymentResponse);
    }
    @PutMapping("/{paymentId}/status")
    public ResponseEntity<PaymentResponse> updateStatus(@PathVariable Long paymentId, @RequestBody @Valid PaymentStatusUpdateRequest request)
    {
        PaymentResponse response=paymentService.updatePaymentStatus(paymentId,request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
