package com.example.order_service11.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDto {

    private Long id;

    @NotNull
    private Long userId;

    @NotNull
    private Long carId;

    private Long washerId;

    @NotBlank
    private String location;

    @NotNull
    private LocalDateTime scheduledTime;

    private String packageName;
    private String addOns;
    private String notes;

    private String status;
}
