package com.ecommerce.paymentservice.service;

import com.ecommerce.paymentservice.entity.Payment;
import com.ecommerce.paymentservice.entity.PaymentStatus;
import com.ecommerce.paymentservice.exception.PaymentNotFoundException;
import com.ecommerce.paymentservice.paymentDTO.PaymentResponse;
import com.ecommerce.paymentservice.paymentDTO.PaymentStatusUpdateRequest;
import com.ecommerce.paymentservice.paymentDTO.RequestPayment;
import com.ecommerce.paymentservice.repository.PaymentRepository;
import com.ecommerce.paymentservice.util.TransactionGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;



@Service
@RequiredArgsConstructor
@Transactional
public class PaymentServiceImpl implements PaymentService{

    private final PaymentRepository paymentRepository;

    @Override
    public PaymentResponse createPayment(RequestPayment request) {
        Payment payment=Payment.builder()
                .orderId(request.getOrderId())
                .amount(request.getAmount())
                .paymentMethod(request.getPaymentMethod())
                .paymentStatus(PaymentStatus.PENDING)
                .transactionId(TransactionGenerator.generate())
                .build();
       Payment savedPayment= paymentRepository.save(payment);
        return mapToResponse(savedPayment);
    }

    @Override
    public PaymentResponse getPaymentByOrderId(String orderId) {
        Payment payment=paymentRepository.findByOrderId(orderId)
                .orElseThrow(()-> new PaymentNotFoundException("payment is not found"));
        return mapToResponse(payment);
    }

    @Override
    public PaymentResponse updatePaymentStatus(Long paymentId, PaymentStatusUpdateRequest request) {
        Payment payment=paymentRepository.findById(paymentId)
                .orElseThrow(()-> new PaymentNotFoundException("Payment id "+paymentId+" doesn't exist"));
        payment.setPaymentStatus(request.getPaymentStatus());
        Payment savedPayment=paymentRepository.save(payment);

        return mapToResponse(savedPayment);


    }
    private PaymentResponse mapToResponse(Payment payment)
    {
        return new PaymentResponse(payment.getId(),payment.getOrderId(),
                payment.getAmount(),payment.getPaymentStatus(),payment.getTransactionId());
    }


}
