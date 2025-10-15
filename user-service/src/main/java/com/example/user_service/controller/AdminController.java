package com.example.user_service.controller;

import com.example.user_service.dto.UserDto;
import com.example.user_service.dto.WasherDto;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@Tag(name = "Admin Controller", description = "Admin-only operations")
@RequiredArgsConstructor
public class AdminController {

    private static final Logger logger = LoggerFactory.getLogger(AdminController.class);

    // Inject your AdminService here when ready
    // private final AdminService adminService;

    @GetMapping("/dashboard")
    @Operation(summary = "Access admin dashboard")
    public ResponseEntity<String> adminDashboard() {
        logger.info("Accessed admin dashboard");
        return ResponseEntity.ok("Welcome, Admin!");
    }

    @GetMapping("/users")
    @Operation(summary = "Get all users")
    public ResponseEntity<?> getAllUsers() {
        logger.info("Fetching all users");
        return ResponseEntity.ok("List of users");
    }

    @PutMapping("/users/{id}")
    @Operation(summary = "Edit user details")
    public ResponseEntity<?> editUser(@PathVariable Long id, @Valid @RequestBody UserDto userDto) {
        logger.info("Editing user with ID {}", id);
        return ResponseEntity.ok("User updated");
    }

    @PatchMapping("/users/{id}/status")
    @Operation(summary = "Set user active/inactive")
    public ResponseEntity<?> setUserStatus(@PathVariable Long id, @RequestParam boolean active) {
        logger.info("Setting user status for ID {} to {}", id, active);
        return ResponseEntity.ok("User status updated");
    }

    @GetMapping("/washers")
    @Operation(summary = "Get all washers")
    public ResponseEntity<?> getAllWashers() {
        logger.info("Fetching all washers");
        return ResponseEntity.ok("List of washers");
    }

    @PostMapping("/washers")
    @Operation(summary = "Add new washer")
    public ResponseEntity<?> addWasher(@Valid @RequestBody WasherDto washerDto) {
        logger.info("Adding new washer");
        return ResponseEntity.ok("Washer added");
    }

    @PutMapping("/washers/{id}")
    @Operation(summary = "Edit washer details")
    public ResponseEntity<?> editWasher(@PathVariable Long id, @Valid @RequestBody WasherDto washerDto) {
        logger.info("Editing washer with ID {}", id);
        return ResponseEntity.ok("Washer updated");
    }

    @PatchMapping("/washers/{id}/status")
    @Operation(summary = "Set washer active/inactive")
    public ResponseEntity<?> setWasherStatus(@PathVariable Long id, @RequestParam boolean active) {
        logger.info("Setting washer status for ID {} to {}", id, active);
        return ResponseEntity.ok("Washer status updated");
    }

    // Repeat similar structure for cars, service plans, add-ons, promo codes, orders, reports, leaderboard

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception ex) {
        logger.error("AdminController error: {}", ex.getMessage());
        return ResponseEntity.status(500).body("Internal server error");
    }
}
