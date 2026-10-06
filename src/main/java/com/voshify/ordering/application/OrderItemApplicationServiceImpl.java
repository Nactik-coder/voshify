package com.voshify.ordering.application;

import com.voshify.ordering.database.posgress.entity.OrderItem;
import com.voshify.ordering.database.posgress.repository.OrderItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderItemApplicationServiceImpl implements OrderItemApplicationService {
    private final OrderItemRepository orderItemRepository;

    @Override
    public OrderItemInfo getOrderItem(UUID orderItemId) {
        OrderItem item = orderItemRepository.findById(orderItemId)
                .orElseThrow(() -> new RuntimeException("Order item not found with id: " + orderItemId));

        UUID orderId = item.getOrder() == null ? null : item.getOrder().getId();

        return new OrderItemInfo(
                item.getId(),
                orderId,
                item.getServiceId(),
                item.getQuantity(),
                item.getPrice(),
                item.getSpecialInstructions()
        );
    }
}
