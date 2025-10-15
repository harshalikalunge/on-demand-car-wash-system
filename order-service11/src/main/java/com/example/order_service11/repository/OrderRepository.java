package com.example.order_service11.repository;



import com.example.order_service11.entity.Order;
import com.example.order_service11.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
    List<Order> findByWasherId(Long washerId);
    List<Order> findByStatus(OrderStatus status);
}

