package com.jimova.SpringECOM.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {}
