package com.example.washerservice.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WasherDto {

    private Long id;

    @NotBlank
    private String name;

    @Email
    private String email;

    @NotBlank
    private String phone;

    private String profilePictureUrl;
    private String location;
    private boolean active;
    private boolean available;
    private double rating;
}
