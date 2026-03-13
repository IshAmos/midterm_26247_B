package com.smart.transport.repository;

import com.smart.transport.model.VehicleDetail;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for VehicleDetail entity.
 */
@Repository
public interface VehicleDetailRepository extends JpaRepository<VehicleDetail, Long> {
    
    // Pagination and sorting support
    Page<VehicleDetail> findAll(Pageable pageable);
}
