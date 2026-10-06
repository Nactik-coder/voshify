package com.voshify.ordering.application;

import com.voshify.ordering.database.posgress.entity.Order;
import com.voshify.ordering.database.posgress.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderApplicationServiceImpl implements OrderApplicationService {
    private final OrderRepository orderRepository;

    @Override
    public OrderInfo getOrder(UUID orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));

        return new OrderInfo(
                order.getId(),
                order.getUserId(),
                order.getRiderId(),
                order.getStoreId(),
                order.getOrderNumber(),
                order.getOrderTime(),
                order.getTotalAmount(),
                order.getPickupAddress(),
                order.getDeliveryAddress(),
                order.getNotes()
        );
    }
}
