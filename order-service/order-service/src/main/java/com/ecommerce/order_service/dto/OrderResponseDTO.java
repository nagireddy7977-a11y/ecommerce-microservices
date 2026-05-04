package com.ecommerce.order_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderResponseDTO {
    private Long id;
    private Long userId;
    private String product;
    private Double amount;
}
