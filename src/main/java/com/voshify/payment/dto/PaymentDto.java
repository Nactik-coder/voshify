package com.voshify.payment.dto;

import com.voshify.payment.database.posgress.entity.enums.Method;
import com.voshify.payment.database.posgress.entity.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class PaymentDto {
    private Long id;
    private Long orderId;
    private Integer orderCount;
    private Float amount;
    private Method method;
    private Status status;
    private String transactionId;
    private LocalDate paidAt;
}
