package com.nicoscandolo.orders.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequestDTO {
    private String product;
    private int quantity;
    private double pricePerUnit;
}
