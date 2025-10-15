package com.example.car_service.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarDto {

    private Long id;

    @NotBlank
    private String make;

    @NotBlank
    private String model;

    @NotBlank
    private String color;

    @NotBlank
    @Size(min = 5, max = 15)
    private String licensePlate;

    private String imageUrl;

    private boolean active;

    @NotNull
    private Long userId;
}
