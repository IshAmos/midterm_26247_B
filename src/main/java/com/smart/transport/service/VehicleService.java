package com.smart.transport.service;

import com.smart.transport.model.Vehicle;
import com.smart.transport.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.Optional;

/**
 * Service class for Vehicle business logic.
 */
@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    public Vehicle save(Vehicle vehicle) {
        if (vehicleRepository.existsByPlateNumber(vehicle.getPlateNumber())) {
            throw new RuntimeException("Plate number already exists");
        }
        return vehicleRepository.save(vehicle);
    }

    public Optional<Vehicle> findById(Long id) {
        return vehicleRepository.findById(id);
    }

    public Page<Vehicle> findAll(Pageable pageable) {
        return vehicleRepository.findAll(pageable);
    }

    public Vehicle update(Long id, Vehicle updatedVehicle) {
        return vehicleRepository.findById(id)
            .map(vehicle -> {
                vehicle.setPlateNumber(updatedVehicle.getPlateNumber());
                vehicle.setType(updatedVehicle.getType());
                return vehicleRepository.save(vehicle);
            }).orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + id));
    }

    public void delete(Long id) {
        vehicleRepository.deleteById(id);
    }
}
