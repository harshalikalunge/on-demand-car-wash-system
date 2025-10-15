package com.example.washerservice.controller;

import com.example.washerservice.dto.CompleteOrderRequest;
import com.example.washerservice.dto.WasherDto;
import com.example.washerservice.service.WasherService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/washers")
@Tag(name = "Washer Controller", description = "Manage washer profiles and availability")
@RequiredArgsConstructor
public class WasherController {

    private final WasherService washerService;
    private static final Logger logger = LoggerFactory.getLogger(WasherController.class);

    @PostMapping
    public ResponseEntity<WasherDto> registerWasher(@Valid @RequestBody WasherDto dto) {
        logger.info("Received request to register washer");
        return ResponseEntity.status(HttpStatus.CREATED).body(washerService.registerWasher(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<WasherDto> getWasher(@PathVariable Long id) {
        return ResponseEntity.ok(washerService.getWasherById(id));
    }

    @GetMapping("/available")
    public ResponseEntity<List<WasherDto>> getAvailableWashers() {
        return ResponseEntity.ok(washerService.getAvailableWashers());
    }

    @GetMapping
    public ResponseEntity<List<WasherDto>> getAllWashers() {
        return ResponseEntity.ok(washerService.getAllWashers());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> setActiveStatus(@PathVariable Long id, @RequestParam boolean active) {
        washerService.setActiveStatus(id, active);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/availability")
    public ResponseEntity<Void> setAvailability(@PathVariable Long id, @RequestParam boolean available) {
        washerService.setAvailability(id, available);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{washerId}/accept-order")
    public ResponseEntity<Void> acceptAssignedOrder(@PathVariable Long washerId) {
        washerService.acceptAssignedOrder(washerId);
        return ResponseEntity.noContent().build();
    }
    @PatchMapping("/{washerId}/complete-order")
    public ResponseEntity<Void> completeOrder(
            @PathVariable Long washerId,
            @Valid @RequestBody CompleteOrderRequest request) {
        washerService.completeOrder(washerId, request);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWasher(@PathVariable Long id) {
        washerService.deleteWasher(id);
        return ResponseEntity.noContent().build();
    }

}
