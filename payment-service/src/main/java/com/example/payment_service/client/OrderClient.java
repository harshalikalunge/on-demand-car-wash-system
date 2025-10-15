package com.example.payment_service.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "order-service")
public interface OrderClient {
    @GetMapping("/orders/{orderId}/exists")
    boolean checkOrderExists(@PathVariable("orderId") Long id);
}

