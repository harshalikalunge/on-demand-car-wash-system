package com.example.washerservice.service;

import com.example.washerservice.client.OrderClient;
import com.example.washerservice.client.PaymentClient;
import com.example.washerservice.dto.CompleteOrderRequest;
import com.example.washerservice.dto.OrderDto;
import com.example.washerservice.dto.PaymentRequest;
import com.example.washerservice.dto.WasherDto;
import com.example.washerservice.entity.Washer;
import com.example.washerservice.exception.ResourceNotFoundException;
import com.example.washerservice.repository.WasherRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WasherService {

    private final WasherRepository washerRepository;
    private final OrderClient orderClient;
    private final PaymentClient paymentClient;
    private static final Logger logger = LoggerFactory.getLogger(WasherService.class);

    public WasherDto registerWasher(WasherDto dto) {
        logger.info("Registering new washer: {}", dto.getEmail());
        Washer washer = toEntity(dto);
        return toDto(washerRepository.save(washer));
    }

    public WasherDto getWasherById(Long id) {
        logger.info("Fetching washer with ID: {}", id);
        Washer washer = washerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Washer not found with ID: " + id));
        return toDto(washer);
    }

    public List<WasherDto> getAvailableWashers() {
        logger.info("Fetching available washers");
        return washerRepository.findByAvailableTrue().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<WasherDto> getAllWashers() {
        logger.info("Fetching all washers");
        return washerRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public void setActiveStatus(Long id, boolean active) {
        logger.info("Setting active status for washer {} to {}", id, active);
        Washer washer = washerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Washer not found with ID: " + id));
        washer.setActive(active);
        washerRepository.save(washer);
    }

    public void setAvailability(Long id, boolean available) {
        logger.info("Setting availability for washer {} to {}", id, available);
        Washer washer = washerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Washer not found with ID: " + id));
        washer.setAvailable(available);
        washerRepository.save(washer);
    }

    public void acceptAssignedOrder(Long washerId) {
        logger.info("Washer {} accepting assigned order", washerId);
        setAvailability(washerId, false);

        OrderDto[] orders = orderClient.getOrdersByWasher(washerId);
        Optional<OrderDto> pendingOrder = Arrays.stream(orders)
                .filter(o -> "PENDING".equalsIgnoreCase(o.getStatus()))
                .findFirst();

        if (pendingOrder.isEmpty()) {
            throw new ResourceNotFoundException("No pending orders found for washer " + washerId);
        }

        Long orderId = pendingOrder.get().getId();
        orderClient.updateOrderStatus(orderId, "ACCEPTED");
        logger.info("Order {} accepted by washer {}", orderId, washerId);
    }

    public void completeOrder(Long washerId, CompleteOrderRequest request) {
        logger.info("Washer {} completing order", washerId);

        OrderDto[] orders = orderClient.getOrdersByWasher(washerId);
        Optional<OrderDto> inProcessOrder = Arrays.stream(orders)
                .filter(o -> "IN_PROCESS".equalsIgnoreCase(o.getStatus()))
                .findFirst();

        if (inProcessOrder.isEmpty()) {
            throw new ResourceNotFoundException("No in-process orders found for washer " + washerId);
        }

        Long orderId = inProcessOrder.get().getId();
        orderClient.updateOrderStatus(orderId, "COMPLETED");

        PaymentRequest payment = new PaymentRequest(orderId, washerId, request.getAfterWashPhotoUrl(), request.getNotes());
        paymentClient.triggerPayment(payment);

        logger.info("Order {} marked as completed by washer {}", orderId, washerId);
    }

    public void deleteWasher(Long id) {
        logger.info("Deleting washer {}", id);
        washerRepository.deleteById(id);
    }

    private WasherDto toDto(Washer washer) {
        return new WasherDto(
                washer.getId(),
                washer.getName(),
                washer.getEmail(),
                washer.getPhone(),
                washer.getProfilePictureUrl(),
                washer.getLocation(),
                washer.isActive(),
                washer.isAvailable(),
                washer.getRating()
        );
    }

    private Washer toEntity(WasherDto dto) {
        Washer washer = new Washer();
        washer.setName(dto.getName());
        washer.setEmail(dto.getEmail());
        washer.setPhone(dto.getPhone());
        washer.setProfilePictureUrl(dto.getProfilePictureUrl());
        washer.setLocation(dto.getLocation());
        washer.setActive(dto.isActive());
        washer.setAvailable(dto.isAvailable());
        washer.setRating(dto.getRating());
        return washer;
    }
}
