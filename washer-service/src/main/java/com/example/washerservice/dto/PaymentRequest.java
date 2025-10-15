package com.example.washerservice.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequest {
    private Long orderId;
    private Long washerId;
    private String photoUrl;
    private String notes;
}
