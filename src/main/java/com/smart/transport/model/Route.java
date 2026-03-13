package com.smart.transport.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.Set;

/**
 * Entity representing a Transport Route.
 * 
 * Logic & Relationships:
 * 1. Many-to-One with Location: Multiple routes can start or end at the same location.
 * 2. Many-to-Many with Vehicle: A route can be served by multiple vehicles, 
 *    and a vehicle can serve multiple routes.
 * 3. Join Table: The relationship is managed via 'route_vehicle' table.
 */
@Entity
@Table(name = "routes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String routeName;

    @Column(nullable = false)
    private String origin;

    @Column(nullable = false)
    private String destination;

    private Double distanceKm;

    /**
     * Many-to-One relationship mapping.
     * Each route is attached to a specific Location (Tourist Site).
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id", nullable = false)
    private Location location;

    /**
     * Many-to-Many relationship mapping.
     * Uses a join table 'route_vehicle' to connect routes and vehicles.
     */
    @ManyToMany
    @JoinTable(
        name = "route_vehicle",
        joinColumns = @JoinColumn(name = "route_id"),
        inverseJoinColumns = @JoinColumn(name = "vehicle_id")
    )
    private Set<Vehicle> vehicles;
}
