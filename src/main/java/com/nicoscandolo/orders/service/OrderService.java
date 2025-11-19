package com.nicoscandolo.orders.service;

import com.nicoscandolo.orders.domain.Order;
import com.nicoscandolo.orders.domain.OrderStatus;
import com.nicoscandolo.orders.dto.OrderRequestDTO;
import com.nicoscandolo.orders.dto.OrderResponseDTO;
import com.nicoscandolo.orders.repository.OrderRepository;
import com.nicoscandolo.orders.service.concurrency.OrderProcessorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Slf4j
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private OrderProcessorService orderProcessorService;

    public OrderResponseDTO createOrder(OrderRequestDTO dto) {
        log.info("Creating order for product: {} with quantity: {}", dto.getProduct(), dto.getQuantity());

        Order order = Order.builder()
                .id(UUID.randomUUID())
                .product(dto.getProduct())
                .quantity(dto.getQuantity())
                .pricePerUnit(dto.getPricePerUnit())
                .totalPrice(dto.getQuantity() * dto.getPricePerUnit())
                .status(OrderStatus.PENDING)
                .createdAt(ZonedDateTime.now())
                .build();

        orderRepository.save(order);
        orderProcessorService.processOrder(order);
        log.info("Order {} queued for processing", order.getId());
        return toResponse(order);
    }

    public List<OrderResponseDTO> getAllOrders() {
        log.info("Retrieving all orders...");
        return orderRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public void deleteOrder(UUID id) {
        log.warn("Deleting order with ID: {}", id);
        orderRepository.delete(id);
    }

    private OrderResponseDTO toResponse(Order order) {
        return OrderResponseDTO.builder()
                .id(order.getId())
                .product(order.getProduct())
                .quantity(order.getQuantity())
                .totalPrice(order.getTotalPrice())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .build();
    }
}
