package com.voshify.catalog.facility.database.posgress.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.voshify.catalog.facility.database.posgress.entity.enums.StoreStatus;

import java.util.HashSet;
import java.util.Set;
import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "stores")
public class Store {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false, length = 500)
    private String address;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(nullable = false, length = 15)
    private String phoneNumber;


    private Double latitude;


    private Double longitude;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StoreStatus status;
}
