
package com.fooddelivery.backend.repository;

import com.fooddelivery.backend.entity.Restaurant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    Optional<Restaurant> findByEmail(String email);
    
    // Get active restaurant by ID
    Optional<Restaurant> findByIdAndActiveTrue(Long id);

    boolean existsByEmail(String email);

    // Get active restaurants only
    Page<Restaurant> findByActiveTrue(Pageable pageable);

    // Search active restaurants only
    Page<Restaurant> findByActiveTrueAndNameContainingIgnoreCase(
            String name,
            Pageable pageable
    );

    Optional<Restaurant> findByIdAndOwnerId(
            Long restaurantId,
            Long ownerId
    );

    boolean existsByIdAndOwnerId(
            Long restaurantId,
            Long ownerId
    );

    Optional<Restaurant> findByIdAndOwnerIdAndActiveTrue(
        Long restaurantId,
        Long ownerId
    );
}
