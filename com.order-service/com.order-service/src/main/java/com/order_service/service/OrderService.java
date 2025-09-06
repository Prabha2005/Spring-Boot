package com.order_service.service;
import org.springframework.stereotype.Service;

import com.order_service.feign.UserClient;
import com.order_service.model.Order;
import com.order_service.model.OrderResponse;
import com.order_service.model.User;
import com.order_service.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
	private final OrderService orderService;


    private final OrderRepository orderRepository;
    private final UserClient userClient;

    public Order saveOrder(Order order) {
        return orderRepository.save(order);
    }

    public OrderResponse getOrderWithUser(Long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow();
        User user = userClient.getUserById(order.getUserId());
        return new OrderResponse(order, user);
    }
}