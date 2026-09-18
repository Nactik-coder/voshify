package com.voshify.ordering.application;

import com.voshify.ordering.database.posgress.entity.Order;
import com.voshify.ordering.database.posgress.entity.OrderItem;
import com.voshify.ordering.database.posgress.repository.OrderItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderItemApplicationServiceImpl implements OrderItemApplicationService {
    private final OrderItemRepository orderItemRepository;

    @Override
    public OrderItemInfo getOrderItem(Long orderItemId) {
        OrderItem item = orderItemRepository.findById(orderItemId)
                .orElseThrow(() -> new RuntimeException("Order item not found with id: " + orderItemId));

        Set<Long> orderIds = item.getOrder() == null ? Set.of()
                : item.getOrder().stream().map(Order::getId).collect(Collectors.toSet());

        return new OrderItemInfo(
                item.getId(),
                orderIds,
                item.getServiceId(),
                item.getQuantity(),
                item.getPrice(),
                item.getSpecialInstructions()
        );
    }
}
