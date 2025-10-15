package com.example.payment_service.dto;


import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequest {

    @NotNull
    private Long orderId;

    @NotNull
    private Long washerId;

    @NotNull
    private String photoUrl;

    private String notes;
}

