package com.example.car_service.controller;

import com.example.car_service.dto.CarDto;
import com.example.car_service.service.CarService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cars")
@Tag(name = "Car Controller", description = "Manage car details")
@RequiredArgsConstructor
public class CarController {

    private final CarService carService;
    private static final Logger logger = LoggerFactory.getLogger(CarController.class);

    @PostMapping
    @Operation(summary = "Add a new car")
    public ResponseEntity<CarDto> addCar(@Valid @RequestBody CarDto carDto) {
        logger.info("Received request to add car");
        return ResponseEntity.status(HttpStatus.CREATED).body(carService.addCar(carDto));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get car by ID")
    public ResponseEntity<CarDto> getCar(@PathVariable Long id) {
        logger.info("Received request to get car with ID: {}", id);
        return ResponseEntity.ok(carService.getCarById(id));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get all cars for a user")
    public ResponseEntity<List<CarDto>> getCarsByUser(@PathVariable Long userId) {
        logger.info("Received request to get cars for userId: {}", userId);
        return ResponseEntity.ok(carService.getCarsByUserId(userId));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update car details")
    public ResponseEntity<CarDto> updateCar(@PathVariable Long id, @Valid @RequestBody CarDto carDto) {
        logger.info("Received request to update car with ID: {}", id);
        return ResponseEntity.ok(carService.updateCar(id, carDto));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Set car active/inactive")
    public ResponseEntity<Void> setCarStatus(@PathVariable Long id, @RequestParam boolean active) {
        logger.info("Received request to set car status for ID: {}", id);
        carService.setCarStatus(id, active);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete car by ID")
    public ResponseEntity<Void> deleteCar(@PathVariable Long id) {
        logger.info("Received request to delete car with ID: {}", id);
        carService.deleteCar(id);
        return ResponseEntity.noContent().build();
    }
}
