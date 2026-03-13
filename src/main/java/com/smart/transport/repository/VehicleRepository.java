package com.smart.transport.repository;

import com.smart.transport.model.Vehicle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Vehicle entity.
 */
@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // Check if vehicle exists by plate number
    boolean existsByPlateNumber(String plateNumber);
    
    // Pagination and sorting support
    Page<Vehicle> findAll(Pageable pageable);
}
