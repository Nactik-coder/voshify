package com.voshify.ordering.controller;

import com.voshify.ordering.database.posgress.entity.OrderItem;
import com.voshify.ordering.service.OrderItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order-items")
public class OrderItemController {
    private final OrderItemService orderItemService;

    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }

    @GetMapping
    public List<OrderItem> getAllOrderItems() {
        return orderItemService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderItem> getOrderItemById(@PathVariable Long id) {
        return orderItemService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<OrderItem> createOrderItem(@Valid @RequestBody OrderItem orderItem) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orderItemService.save(orderItem));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderItem> updateOrderItem(@PathVariable Long id, @Valid @RequestBody OrderItem orderItemDetails) {
        return orderItemService.findById(id)
                .map(existingOrderItem -> {
                    existingOrderItem.setOrder(orderItemDetails.getOrder());
                    existingOrderItem.setServiceId(orderItemDetails.getServiceId());
                    existingOrderItem.setQuantity(orderItemDetails.getQuantity());
                    existingOrderItem.setPrice(orderItemDetails.getPrice());
                    existingOrderItem.setSpecialInstructions(orderItemDetails.getSpecialInstructions());
                    return ResponseEntity.ok(orderItemService.save(existingOrderItem));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrderItem(@PathVariable Long id) {
        if (!orderItemService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        orderItemService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
