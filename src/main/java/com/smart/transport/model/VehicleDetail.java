package com.smart.transport.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entity representing technical specifications of a Vehicle.
 * 
 * Logic & Relationships:
 * 1. One-to-One with Vehicle: This is the child side, linked via 'vehicle_id'.
 */
@Entity
@Table(name = "vehicle_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer capacity;
    private String manufacturer;
    private Integer yearOfManufacture;
    private String color;

    /**
     * Connection to the partner entity.
     */
    @OneToOne
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;
}
