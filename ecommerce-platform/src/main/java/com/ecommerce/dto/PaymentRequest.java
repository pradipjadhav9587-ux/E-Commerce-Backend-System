package com.ecommerce.dto;

import lombok.Data;

@Data
public class PaymentRequest {
    private Long userId;
    private double amount;
}