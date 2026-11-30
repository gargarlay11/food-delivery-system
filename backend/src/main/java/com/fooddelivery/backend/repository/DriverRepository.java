
package com.fooddelivery.backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fooddelivery.backend.entity.Driver;
import com.fooddelivery.backend.entity.DriverStatus;

public interface DriverRepository extends JpaRepository<Driver, Long> {

    Optional<Driver> findByUserEmailIgnoreCase(String email);

    boolean existsByUserEmailIgnoreCase(String email);

    boolean existsByVehiclePlate(String vehiclePlate);

    Optional<Driver> findByIdAndStatus(
            Long id,
            DriverStatus status
    );
}
