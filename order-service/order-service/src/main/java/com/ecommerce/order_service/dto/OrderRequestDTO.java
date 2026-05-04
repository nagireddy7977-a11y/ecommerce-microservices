package com.ecommerce.order_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class OrderRequestDTO {
    @NotNull(message = "UserId is required")
    private Long userId;
    @NotBlank(message = "Product name required")
    private String product;
    @NotNull(message = "Amount is required")
    private Double amount;
}
