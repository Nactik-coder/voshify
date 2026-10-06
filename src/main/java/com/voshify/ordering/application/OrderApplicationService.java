package com.voshify.ordering.application;

import java.util.UUID;

public interface OrderApplicationService {
    OrderInfo getOrder(UUID orderId);
}
