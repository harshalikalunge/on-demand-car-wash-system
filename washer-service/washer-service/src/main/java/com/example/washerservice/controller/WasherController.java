package com.example.washerservice.controller;



import com.example.washerservice.entity.Washer;
import com.example.washerservice.service.WasherService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/washers")
public class WasherController {

    private final WasherService washerService;

    public WasherController(WasherService washerService) {
        this.washerService = washerService;
    }

    @Operation(summary = "Get all washers")
    @GetMapping
    public List<Washer> getAllWashers() {
        return washerService.getAllWashers();
    }

    @Operation(summary = "Get washer by ID")
    @GetMapping("/{id}")
    public Optional<Washer> getWasherById(@PathVariable Long id) {
        return washerService.getWasherById(id);
    }

    @Operation(summary = "Create a new washer")
    @PostMapping
    public Washer createWasher(@RequestBody Washer washer) {
        return washerService.createWasher(washer);
    }

    @Operation(summary = "Delete a washer by ID")
    @DeleteMapping("/{id}")
    public void deleteWasher(@PathVariable Long id) {
        washerService.deleteWasher(id);
    }
}

