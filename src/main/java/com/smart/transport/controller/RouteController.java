package com.smart.transport.controller;

import com.smart.transport.model.Route;
import com.smart.transport.service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for Route management.
 */
@RestController
@RequestMapping("/api/routes")
public class RouteController {

    @Autowired
    private RouteService routeService;

    @PostMapping
    public ResponseEntity<Route> create(@RequestBody Route route) {
        return ResponseEntity.ok(routeService.save(route));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Route> getById(@PathVariable Long id) {
        return routeService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Requirement 3: Implementation of Pagination and Sorting.
     * 
     * Logic:
     * - The 'Pageable' object encapsulates the page number, size, and sorting direction.
     * - Sorting: Verified by 'Sort.by(sortBy)' which tells the database which column to order.
     * - Performance: Large datasets are split into pages, reducing the data transfer 
     *   between the database and the application.
     */
    @GetMapping
    public ResponseEntity<Page<Route>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String dir) {
        
        Sort sort = dir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return ResponseEntity.ok(routeService.findAll(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Route> update(@PathVariable Long id, @RequestBody Route route) {
        return ResponseEntity.ok(routeService.update(id, route));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        routeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{routeId}/vehicles/{vehicleId}")
    public ResponseEntity<Route> assignVehicle(
            @PathVariable Long routeId,
            @PathVariable Long vehicleId) {
        return ResponseEntity.ok(routeService.assignVehicleToRoute(routeId, vehicleId));
    }
}
