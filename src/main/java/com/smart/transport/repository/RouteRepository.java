package com.smart.transport.repository;

import com.smart.transport.model.Route;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Route entity.
 */
@Repository
public interface RouteRepository extends JpaRepository<Route, Long> {

    // Check if route exists by route name
    boolean existsByRouteName(String routeName);
    
    // Pagination and sorting support
    Page<Route> findAll(Pageable pageable);
}
