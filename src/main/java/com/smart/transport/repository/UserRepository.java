package com.smart.transport.repository;

import com.smart.transport.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository interface for User entity.
 * 
 * Spring Data JPA & JPQL Logic:
 * 1. existsByEmail(): Used to check if an email is already taken before registration.
 * 2. @Query (JPQL): Allows complex joins. Here we join User with Location to filter by
 *    Province qualities (code or name) in a single database round-trip.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Existence check for email uniqueness.
     */
    boolean existsByEmail(String email);

    /**
     * Requirement 8: Retrieve all users from a given province using code OR name.
     * Uses JPQL (Java Persistence Query Language) to join with the Location entity.
     */
    @Query("SELECT u FROM User u JOIN u.location l WHERE l.code = :code OR l.name = :name")
    List<User> findUsersByLocationCodeOrName(@Param("code") String code, @Param("name") String name);

    // Pagination and sorting support
    Page<User> findAll(Pageable pageable);
}
