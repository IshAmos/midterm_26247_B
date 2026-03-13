package com.smart.transport.repository;

import com.smart.transport.model.ELocation;
import com.smart.transport.model.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Location entity.
 * 
 * Spring Data JPA Logic:
 * 1. existsByXXX(): Dynamically generates a 'SELECT COUNT(*) ... WHERE 
 * 2. Pagination: Extends JpaRepository which provides findAll(Pageable) for efficient data retrieval.
 */
@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {
    
    // Pagination and sorting support
    Page<Location> findAll(Pageable pageable);

    // Existence checking as per rubric
    boolean existsByCode(String code);
    boolean existsByName(String name);

    // Hierarchical queries
    List<Location> findByType(ELocation type);
    List<Location> findByParentId(Long parentId);
    List<Location> findByParent(Location parent);
    Optional<Location> findByCode(String code);
}
