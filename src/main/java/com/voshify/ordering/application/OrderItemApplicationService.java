package com.voshify.ordering.application;

import java.util.UUID;

public interface OrderItemApplicationService {
    OrderItemInfo getOrderItem(UUID orderItemId);
}
