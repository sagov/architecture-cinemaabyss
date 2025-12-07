package com.yapracticum.cinemaabus_event.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PaymentRequest implements Serializable {
    @JsonProperty("payment_id")
    private Long paymentId;
    @JsonProperty("user_id")
    private Long userId;
    private BigDecimal amount;
    private String status;
    private LocalDateTime timestamp;
    @JsonProperty("method_type")
    private String methodType;
}
