package com.example.payment_service.service;

import com.example.payment_service.dto.PaymentRequest;
import com.example.payment_service.entity.Payment;
import com.example.payment_service.exception.ResourceNotFoundException;
import com.example.payment_service.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private static final Logger logger = LoggerFactory.getLogger(PaymentService.class);

    public void processPayment(PaymentRequest request) {
        logger.info("Simulating payment for order {}", request.getOrderId());

        // Simulate gateway metadata
        String mockGatewayOrderId = "order_" + UUID.randomUUID();
        String mockTransactionId = "txn_" + UUID.randomUUID();

        Payment payment = new Payment();
        payment.setOrderId(request.getOrderId());
        payment.setWasherId(request.getWasherId());
        payment.setPhotoUrl(request.getPhotoUrl());
        payment.setNotes(request.getNotes());
        payment.setAmount(299.0); // Flat rate
        payment.setTimestamp(LocalDateTime.now());

        // Simulated gateway fields
        payment.setGatewayOrderId(mockGatewayOrderId);
        payment.setTransactionId(mockTransactionId);
        payment.setPaymentMethod("UPI");
        payment.setStatus("SUCCESS");

        try {
            Thread.sleep(1000); // Simulate latency
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        logger.info("Mock payment completed: txnId={}, method={}, status={}",
                mockTransactionId, "UPI", "SUCCESS");

        paymentRepository.save(payment);
    }

    public Payment getReceipt(Long orderId) {
        logger.info("Fetching receipt for order {}", orderId);
        return paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Receipt not found for order " + orderId));
    }
}
