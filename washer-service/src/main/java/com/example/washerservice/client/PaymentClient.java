package com.example.washerservice.client;

import com.example.washerservice.dto.PaymentRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "payment-service", url = "${payment.service.url}")
public interface PaymentClient {

    @PostMapping("/payments")
    void triggerPayment(@RequestBody PaymentRequest request);
}
