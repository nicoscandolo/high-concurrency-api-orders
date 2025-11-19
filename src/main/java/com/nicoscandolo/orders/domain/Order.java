package com.nicoscandolo.orders.domain;


import lombok.*;

import java.time.ZonedDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Order {
    private UUID id;
    private String product;
    private int quantity;
    private double pricePerUnit;
    private double totalPrice;
    private OrderStatus status;
    private ZonedDateTime createdAt;
}
