package com.smart.transport.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entity representing detailed information about a User.
 * 
 * Logic & Relationships:
 * 1. One-to-One with User: This is the child side of the relationship. 
 *    It contains the 'user_id' foreign key.
 */
@Entity
@Table(name = "user_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String address;

    /**
     * Identity mapping.
     * Connected to User through a foreign key 'user_id'.
     */
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
