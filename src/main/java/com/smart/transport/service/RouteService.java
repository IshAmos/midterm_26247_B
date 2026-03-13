package com.smart.transport.service;

import com.smart.transport.model.Route;
import com.smart.transport.model.Vehicle;
import com.smart.transport.repository.RouteRepository;
import com.smart.transport.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.Optional;

/**
 * Service class for Route business logic.
 */
@Service
public class RouteService {

    @Autowired
    private RouteRepository routeRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    public Route save(Route route) {
        if (routeRepository.existsByRouteName(route.getRouteName())) {
            throw new RuntimeException("Route name already exists");
        }
        return routeRepository.save(route);
    }

    public Optional<Route> findById(Long id) {
        return routeRepository.findById(id);
    }

    public Page<Route> findAll(Pageable pageable) {
        return routeRepository.findAll(pageable);
    }

    public Route update(Long id, Route updatedRoute) {
        return routeRepository.findById(id)
            .map(route -> {
                route.setRouteName(updatedRoute.getRouteName());
                route.setOrigin(updatedRoute.getOrigin());
                route.setDestination(updatedRoute.getDestination());
                route.setDistanceKm(updatedRoute.getDistanceKm());
                return routeRepository.save(route);
            }).orElseThrow(() -> new RuntimeException("Route not found with id: " + id));
    }

    public void delete(Long id) {
        routeRepository.deleteById(id);
    }

    /**
     * Requirement 4: Implementation of Many-to-Many relationship.
     * 
     * Logic:
     * - This method adds a Vehicle to a Route's vehicle set.
     * - Relationship: Hibernate manages the relationship through the 'route_vehicle' 
     *   join table specified in the Route entity.
     * - Join Table: When routeRepository.save(route) is called, Hibernate inserts 
     *    a new record into 'route_vehicle' with both the route_id and vehicle_id.
     */
    public Route assignVehicleToRoute(Long routeId, Long vehicleId) {
        Route route = routeRepository.findById(routeId)
            .orElseThrow(() -> new RuntimeException("Route not found"));
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
            .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        route.getVehicles().add(vehicle);
        return routeRepository.save(route);
    }
}
