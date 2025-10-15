package com.example.order_service11.service;

import com.example.order_service11.dto.OrderDto;
import com.example.order_service11.entity.Order;
import com.example.order_service11.entity.OrderStatus;
import com.example.order_service11.exception.ResourceNotFoundException;
import com.example.order_service11.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);

    public OrderDto createOrder(OrderDto dto) {
        logger.info("Creating order for userId: {}", dto.getUserId());
        Order order = toEntity(dto);
        return toDto(orderRepository.save(order));
    }

    public List<OrderDto> getOrdersByUser(Long userId) {
        logger.info("Fetching orders for userId: {}", userId);
        return orderRepository.findByUserId(userId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<OrderDto> getOrdersByWasher(Long washerId) {
        logger.info("Fetching orders for washerId: {}", washerId);
        return orderRepository.findByWasherId(washerId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<OrderDto> getOrdersByStatus(String status) {
        logger.info("Fetching orders with status: {}", status);
        OrderStatus orderStatus = OrderStatus.valueOf(status.toUpperCase());
        return orderRepository.findByStatus(orderStatus).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public void updateStatus(Long id, String status) {
        logger.info("Updating status of order {} to {}", id, status);
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));
        order.setStatus(OrderStatus.valueOf(status.toUpperCase()));
        orderRepository.save(order);
    }

    public void assignWasher(Long id, Long washerId) {
        logger.info("Assigning washer {} to order {}", washerId, id);
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));
        order.setWasherId(washerId);
        order.setStatus(OrderStatus.ACCEPTED);
        orderRepository.save(order);
    }

    private OrderDto toDto(Order order) {
        return new OrderDto(
                order.getId(),
                order.getUserId(),
                order.getCarId(),
                order.getWasherId(),
                order.getLocation(),
                order.getScheduledTime(),
                order.getPackageName(),
                order.getAddOns(),
                order.getNotes(),
                order.getStatus().name()
        );
    }

    private Order toEntity(OrderDto dto) {
        Order order = new Order();
        order.setUserId(dto.getUserId());
        order.setCarId(dto.getCarId());
        order.setWasherId(dto.getWasherId());
        order.setLocation(dto.getLocation());
        order.setScheduledTime(dto.getScheduledTime());
        order.setPackageName(dto.getPackageName());
        order.setAddOns(dto.getAddOns());
        order.setNotes(dto.getNotes());
        return order;
    }
}
