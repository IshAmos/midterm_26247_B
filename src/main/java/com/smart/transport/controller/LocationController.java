package com.smart.transport.controller;

import com.smart.transport.model.ELocation;
import com.smart.transport.model.Location;
import com.smart.transport.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for Location management.
 */
@RestController
@RequestMapping("/api/locations")
public class LocationController {

    @Autowired
    private LocationService locationService;

    @GetMapping("/provinces")
    public ResponseEntity<List<Location>> getAllProvinces() {
        return ResponseEntity.ok(locationService.getAllProvinces());
    }

    @GetMapping("/by-parent/{parentId}")
    public ResponseEntity<List<Location>> getLocationsByParent(@PathVariable Long parentId) {
        return ResponseEntity.ok(locationService.getLocationsByParent(parentId));
    }

    @GetMapping("/by-type/{type}")
    public ResponseEntity<List<Location>> getLocationsByType(@PathVariable ELocation type) {
        return ResponseEntity.ok(locationService.getLocationsByType(type));
    }

    @PostMapping
    public ResponseEntity<Location> create(@RequestBody Location location) {
        return ResponseEntity.ok(locationService.save(location));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Location> getById(@PathVariable Long id) {
        return locationService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Requirement 3: Implementation of Pagination and Sorting.
     * 
     * Pagination Logic: 
     * - Uses 'Pageable' to limit the result set at the database level (LIMIT/OFFSET).
     * - Performance: Prevents loading thousands of records into memory at once, reducing 
     *   latency and server resource consumption.
     * 
     * Sorting Logic:
     * - Uses 'Sort' object to specify the column and direction (ASC/DESC).
     * - Explanation: Spring Data JPA translates this into an 'ORDER BY' SQL clause.
     */
    @GetMapping
    public ResponseEntity<Page<Location>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String dir) {
        
        Sort sort = dir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return ResponseEntity.ok(locationService.findAll(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Location> update(@PathVariable Long id, @RequestBody Location location) {
        return ResponseEntity.ok(locationService.update(id, location));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        locationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
