package com.voshify.catalog.facility.database.posgress.entity;
import com.voshify.catalog.facility.database.posgress.entity.enums.ServiceCategory;
import com.voshify.catalog.facility.database.posgress.entity.enums.ServiceUnitType;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(
        name = "services",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_service_name_category",
                        columnNames = {"name", "category"}
                )
        }
)
public class Services {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(
            name = "price_per_unit",
            nullable = false,
            precision = 10,
            scale = 2
    )
    private BigDecimal pricePerUnit;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ServiceUnitType unitType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ServiceCategory category;

    @Column(nullable = false)
    private boolean active = true;
}