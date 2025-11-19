package com.nicoscandolo.orders.dto;

import com.nicoscandolo.orders.domain.OrderStatus;
import lombok.*;

import java.time.ZonedDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponseDTO {
    private UUID id;
    private String product;
    private int quantity;
    private double totalPrice;
    private OrderStatus status;
    private ZonedDateTime createdAt;
}
