package com.voshify.ordering.controller;

import com.voshify.ordering.database.posgress.entity.Order;
import com.voshify.ordering.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        return orderService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@Valid @RequestBody Order order) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.save(order));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(@PathVariable Long id, @Valid @RequestBody Order orderDetails) {
        return orderService.findById(id)
                .map(existingOrder -> {
                    existingOrder.setUserId(orderDetails.getUserId());
                    existingOrder.setRiderId(orderDetails.getRiderId());
                    existingOrder.setStoreId(orderDetails.getStoreId());
                    existingOrder.setOrderNumber(orderDetails.getOrderNumber());
                    existingOrder.setOrderTime(orderDetails.getOrderTime());
                    existingOrder.setTotalAmount(orderDetails.getTotalAmount());
                    existingOrder.setPickupAddress(orderDetails.getPickupAddress());
                    existingOrder.setDeliveryAddress(orderDetails.getDeliveryAddress());
                    existingOrder.setNotes(orderDetails.getNotes());
                    return ResponseEntity.ok(orderService.save(existingOrder));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        if (!orderService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        orderService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
