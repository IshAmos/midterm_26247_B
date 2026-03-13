package com.smart.transport.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

/**
 * Entity representing a Administrative Location in Rwanda (Province, District, etc.).
 * 
 * Logic & Relationships:
 * 1. Self-Join (Hierarchy): Uses a @ManyToOne 'parent' and @OneToMany 'children' 
 *    relationship to represent the administrative hierarchy.
 * 2. One-to-Many with Route: A location can be a starting point or destination for many routes.
 * 3. Type: Distinguishes between Province, District, Sector, Cell, and Village using ELocation.
 */
@Entity
@Table(name = "locations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true)
    private String code;

    @Column(length = 1000)
    private String description;

    /**
     * Enum type for the location level.
     * Persisted as a String for better database readability.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private ELocation type;

    /**
     * Self-referencing Many-to-One relationship.
     * Represents the parent administrative unit (e.g., District is parent of Sector).
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Location parent;

    /**
     * One-to-Many relationship with Route.
     * Mapping: 'location' side in Route entity holds the foreign key.
     */
    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL)
    private List<Route> routes;
}
