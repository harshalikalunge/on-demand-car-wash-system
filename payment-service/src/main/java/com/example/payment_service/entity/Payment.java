package com.example.payment_service.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Long orderId;

    @NotNull
    private Long washerId;

    @NotNull
    private String photoUrl;

    private String notes;

    @NotNull
    private Double amount;

    private LocalDateTime timestamp;

    private String transactionId;
    private String gatewayOrderId;
    private String paymentMethod; // e.g., "UPI", "Card"
    private String status;        // e.g., "SUCCESS", "FAILED"

}
