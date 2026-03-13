package com.smart.transport.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entity representing a User of the system.
 * 
 * Logic & Relationships:
 * 1. One-to-One with UserProfile: Each user has exactly one profile containing 
 *    personal details. The 'user' field in UserProfile is the owner of the relationship.
 * 2. Many-to-One with Location: Many users can belong to the same Province (represented as a Location).
 */
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    /**
     * One-to-One relationship mapping.
     * 'mappedBy' indicates that the UserProfile entity owns the relationship.
     */
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private UserProfile profile;

    /**
     * Many-to-One relationship with Location.
     * Represents the user's home Province/Location.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id")
    private Location location;
}
