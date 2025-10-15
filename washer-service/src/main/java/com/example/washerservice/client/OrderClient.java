package com.example.washerservice.client;

import com.example.washerservice.dto.OrderDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "order-service", url = "${order.service.url}")
public interface OrderClient {

    @GetMapping("/orders/washer/{washerId}")
    OrderDto[] getOrdersByWasher(@PathVariable Long washerId);

    @PutMapping("/orders/{orderId}/status")
    void updateOrderStatus(@PathVariable Long orderId, @RequestParam String status);

}
