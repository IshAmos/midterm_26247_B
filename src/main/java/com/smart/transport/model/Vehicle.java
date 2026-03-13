package com.smart.transport.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.Set;

/**
 * Entity representing a Transport Vehicle.
 * 
 * Logic & Relationships:
 * 1. One-to-One with VehicleDetail: Each vehicle has specific technical details.
 * 2. Many-to-Many with Route: A vehicle can serve multiple routes. 
 *    The 'mappedBy' indicates that Route is the owner of the relationship.
 */
@Entity
@Table(name = "vehicles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String plateNumber;

    @Column(nullable = false)
    private String type;

    /**
     * One-to-One relationship mapping.
     */
    @OneToOne(mappedBy = "vehicle", cascade = CascadeType.ALL)
    private VehicleDetail detail;

    /**
     * Many-to-Many relationship mapping (Inverse side).
     */
    @ManyToMany(mappedBy = "vehicles")
    private Set<Route> routes;
}
