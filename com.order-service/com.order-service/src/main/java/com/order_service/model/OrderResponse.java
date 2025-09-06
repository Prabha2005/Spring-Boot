package com.order_service.model;

import lombok.*;

@Data
@AllArgsConstructor
public class OrderResponse {
    private Order order;
    private User user;
}
