package com.example.payment_service.controller;

import com.example.payment_service.dto.PaymentRequest;
import com.example.payment_service.entity.Payment;
import com.example.payment_service.service.PaymentService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.Event;
import com.stripe.model.PaymentIntent;
import com.stripe.net.ApiResource;
import com.stripe.net.Webhook;

@RestController
@RequestMapping("/payments")
@Tag(name = "Payment Gateway", description = "Simulated payment processing and receipt generation")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private static final Logger logger = LoggerFactory.getLogger(PaymentController.class);

    @Value("${stripe.secret:}")
    private String stripeSecret;

    @Value("${stripe.webhook.secret:}")
    private String stripeWebhookSecret;

    @PostMapping
    public ResponseEntity<Void> triggerPayment(@Valid @RequestBody PaymentRequest request) {
        logger.info("Received payment trigger for order {}", request.getOrderId());
        paymentService.processPayment(request);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/receipts/{orderId}")
    public ResponseEntity<Map<String, Object>> getReceipt(@PathVariable Long orderId) {
        logger.info("Received receipt request for order {}", orderId);
        Payment payment = paymentService.getReceipt(orderId);

        Map<String, Object> receipt = new LinkedHashMap<>();
        receipt.put("orderId", payment.getOrderId());
        receipt.put("washerId", payment.getWasherId());
        receipt.put("amount", payment.getAmount());
        receipt.put("transactionId", payment.getTransactionId());
        receipt.put("gatewayOrderId", payment.getGatewayOrderId());
        receipt.put("paymentMethod", payment.getPaymentMethod());
        receipt.put("status", payment.getStatus());
        receipt.put("timestamp", payment.getTimestamp());
        receipt.put("photoUrl", payment.getPhotoUrl());
        receipt.put("notes", payment.getNotes());

        return ResponseEntity.ok(receipt);
    }

    @PostMapping("/stripe/create-intent")
    public ResponseEntity<Map<String, Object>> createStripePaymentIntent(@RequestBody Map<String, Object> body) throws StripeException {
        Stripe.apiKey = stripeSecret;
        long amount = ((Number) body.getOrDefault("amount", 29900)).longValue();
        String currency = String.valueOf(body.getOrDefault("currency", "usd"));

        Map<String, Object> params = new LinkedHashMap<>();
        params.put("amount", amount);
        params.put("currency", currency);
        params.put("automatic_payment_methods", Map.of("enabled", true));

        PaymentIntent intent = PaymentIntent.create(params);
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("clientSecret", intent.getClientSecret());
        response.put("id", intent.getId());
        return ResponseEntity.ok(response);
    }

    @PostMapping(value = "/stripe/webhook", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> stripeWebhook(@RequestHeader(name = "Stripe-Signature", required = false) String signature,
                                              @RequestBody String payload) throws StripeException {
        if (stripeWebhookSecret == null || stripeWebhookSecret.isEmpty()) {
            logger.warn("Stripe webhook secret not configured; skipping signature verification");
            return ResponseEntity.noContent().build();
        }
        Event event = Webhook.constructEvent(payload, signature, stripeWebhookSecret);
        logger.info("Received Stripe event: {}", event.getType());
        // In a real system, handle payment_intent.succeeded/failed here.
        return ResponseEntity.noContent().build();
    }
}
