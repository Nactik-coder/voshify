package com.voshify.logistics.database.posgress.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.voshify.logistics.database.posgress.entity.enums.RiderVehicle;
import com.voshify.logistics.database.posgress.entity.enums.RiderStatus;
import com.voshify.shared.web.annotation.Contact;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "riders")
public class Rider {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Column(unique = true, nullable = false)
    private String phoneNumber;
    private String vehicleNumber;
    @Enumerated(EnumType.STRING)
    private RiderVehicle vehicleType;
    @Enumerated(EnumType.STRING)
    private RiderStatus status;
}
