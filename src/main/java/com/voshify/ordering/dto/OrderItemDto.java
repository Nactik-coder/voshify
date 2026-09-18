package com.voshify.ordering.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class OrderItemDto {
    private Long id;
    private Set<Long> orderIds;
    private Long serviceId;
    private Integer quantity;
    private Float price;
    private String specialInstructions;
}
