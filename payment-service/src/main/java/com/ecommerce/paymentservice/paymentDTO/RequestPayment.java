package com.ecommerce.paymentservice.paymentDTO;

import com.ecommerce.paymentservice.entity.PaymentMethod;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RequestPayment {
    @NotNull
    private String orderId;
    @Positive
    private BigDecimal amount;
    @NotNull
    private PaymentMethod paymentMethod;
}
