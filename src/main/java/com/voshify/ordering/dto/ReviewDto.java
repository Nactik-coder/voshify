package com.voshify.ordering.dto;

import com.voshify.ordering.database.posgress.entity.enums.Rating;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class ReviewDto {
    private Long id;
    private Long orderId;
    private Long userId;
    private Long storeId;
    private Rating rating;
    private String comment;
}
