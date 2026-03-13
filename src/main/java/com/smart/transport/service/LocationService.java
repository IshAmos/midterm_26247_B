package com.smart.transport.service;

import com.smart.transport.model.ELocation;
import com.smart.transport.model.Location;
import com.smart.transport.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class for Location business logic.
 */
@Service
public class LocationService {

    @Autowired
    private LocationRepository locationRepository;

    public List<Location> getAllProvinces() {
        return locationRepository.findByType(ELocation.Province);
    }

    public List<Location> getLocationsByParent(Long parentId) {
        if (parentId == null) {
            return getAllProvinces();
        }
        return locationRepository.findByParentId(parentId);
    }

    public List<Location> getLocationsByType(ELocation type) {
        return locationRepository.findByType(type);
    }

    public Optional<Location> findById(Long id) {
        return locationRepository.findById(id);
    }

    public Page<Location> findAll(Pageable pageable) {
        return locationRepository.findAll(pageable);
    }

    /**
     * Requirement 2: Implementation of saving Location.
     * 
     * Logic:
     * - The method receives a Location object (data).
     * - Relationships: If the location has a 'parent' (e.g., a Sector belongs to a District), 
     *   Hibernate manages the foreign key 'parent_id' automatically during save.
     * - Persistence: locationRepository.save() uses the EntityManager to persist the entity 
     *   to the 'locations' table.
     */
    public Location save(Location location) {
        return locationRepository.save(location);
    }

    public Location update(Long id, Location updatedLocation) {
        return locationRepository.findById(id)
            .map(location -> {
                location.setName(updatedLocation.getName());
                location.setDescription(updatedLocation.getDescription());
                location.setCode(updatedLocation.getCode());
                location.setType(updatedLocation.getType());
                location.setParent(updatedLocation.getParent());
                return locationRepository.save(location);
            }).orElseThrow(() -> new RuntimeException("Location not found with id: " + id));
    }

    public void delete(Long id) {
        locationRepository.deleteById(id);
    }

    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }
}
