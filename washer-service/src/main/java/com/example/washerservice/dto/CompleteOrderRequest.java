package com.example.washerservice.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompleteOrderRequest {
    private String afterWashPhotoUrl;
    private String notes;
}
