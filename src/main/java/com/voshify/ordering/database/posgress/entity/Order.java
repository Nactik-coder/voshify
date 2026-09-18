package com.voshify.ordering.database.posgress.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.voshify.shared.infrastructure.audit.AuditableBaseEntity;
import jakarta.persistence.Table;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "orders")
public class Order extends AuditableBaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Cross-module reference → ID only
    @Column(name = "user_id", nullable = false)
    private Long userId;

    // Cross-module reference → ID only
    @Column(name = "rider_id")
    private Long riderId;

    // Cross-module reference → ID only
    @Column(name = "store_id", nullable = false)
    private Long storeId;

    @Column(unique = true, nullable = false)
    private String orderNumber;

    @ManyToMany(mappedBy = "order")
    @JsonIgnore
    private Set<OrderItem> orderItems = new HashSet<>();

    @OneToOne(mappedBy = "order")
    @JsonIgnore
    private Review rewiew;

    @PrePersist
    void prePersist() {
        if(this.orderTime == null) {
            this.orderTime = LocalDateTime.now();
        }
        if (this.orderNumber == null) {
            this.orderNumber = generateOrderNumber();
        }
    }

    private String generateOrderNumber() {
        return "VSH-" + UUID.randomUUID()
                .toString()
                .substring(0, 8)
                .toUpperCase();
    }

    private LocalDateTime orderTime;
    @Column(
            name = "total_amount",
            nullable = false,
            precision = 12,
            scale = 2
    )
    private BigDecimal totalAmount;
    private String pickupAddress;
    private String deliveryAddress;
    private String notes;

}
