package com.ecommerce.paymentservice.paymentDTO;

import lombok.*;

import java.math.BigDecimal;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GatewayOrderResponse {
    private String gatewayOrderId;
    private String currency;
    private BigDecimal amount;
    private String status;
    private String gatewayName;

}
