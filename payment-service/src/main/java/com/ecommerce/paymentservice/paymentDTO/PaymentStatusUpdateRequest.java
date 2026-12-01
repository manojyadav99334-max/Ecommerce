package com.ecommerce.paymentservice.paymentDTO;

import com.ecommerce.paymentservice.entity.PaymentStatus;
import jakarta.validation.constraints.NotNull;

public class PaymentStatusUpdateRequest {
    @NotNull
    PaymentStatus paymentStatus;
}
