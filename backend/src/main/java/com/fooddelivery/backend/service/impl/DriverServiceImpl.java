
package com.fooddelivery.backend.service.impl;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.fooddelivery.backend.dto.DriverProfileRequest;
import com.fooddelivery.backend.dto.DriverResponse;
import com.fooddelivery.backend.entity.Driver;
import com.fooddelivery.backend.entity.DriverStatus;
import com.fooddelivery.backend.entity.User;
import com.fooddelivery.backend.repository.DriverRepository;
import com.fooddelivery.backend.repository.UserRepository;
import com.fooddelivery.backend.service.DriverService;

@Service
@Transactional
public class DriverServiceImpl implements DriverService {

    private final DriverRepository driverRepository;
    private final UserRepository userRepository;

    public DriverServiceImpl(
            DriverRepository driverRepository,
            UserRepository userRepository
    ) {
        this.driverRepository = driverRepository;
        this.userRepository = userRepository;
    }

    @Override
    public DriverResponse createDriverProfile(
            DriverProfileRequest request,
            String email
    ) {

        User user = userRepository
                .findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found"
                        )
                );

        boolean isDriver = user.getRoles()
                .stream()
                .anyMatch(role ->
                        "ROLE_DRIVER".equals(role.getName())
                );

        if (!isDriver) {
            throw new AccessDeniedException(
                    "Only users with ROLE_DRIVER can create a driver profile"
            );
        }

        if (driverRepository.existsByUserEmailIgnoreCase(email)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Driver profile already exists"
            );
        }

        if (driverRepository.existsByVehiclePlate(
                request.getVehiclePlate().trim())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Vehicle plate already registered"
            );
        }

        Driver driver = new Driver();
        driver.setUser(user);
        driver.setPhoneNumber(request.getPhoneNumber().trim());
        driver.setVehicleType(request.getVehicleType().trim());
        driver.setVehiclePlate(request.getVehiclePlate().trim());
        driver.setStatus(DriverStatus.OFFLINE);

        Driver savedDriver = driverRepository.save(driver);

        return mapToResponse(savedDriver);
    }

    @Override
    @Transactional(readOnly = true)
    public DriverResponse getMyDriverProfile(String email) {

        Driver driver = driverRepository
                .findByUserEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Driver profile not found"
                        )
                );

        return mapToResponse(driver);
    }

    @Override
    public DriverResponse updateAvailability(
            DriverStatus status,
            String email
    ) {

        if (status == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Driver status is required"
            );
        }

        if (status == DriverStatus.BUSY) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "BUSY status is managed by the system"
            );
        }

        Driver driver = driverRepository
                .findByUserEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Driver profile not found"
                        )
                );

        driver.setStatus(status);

        Driver updatedDriver = driverRepository.save(driver);

        return mapToResponse(updatedDriver);
    }

    private DriverResponse mapToResponse(Driver driver) {

        return new DriverResponse(
                driver.getId(),
                driver.getUser().getUsername(),
                driver.getUser().getEmail(),
                driver.getPhoneNumber(),
                driver.getVehicleType(),
                driver.getVehiclePlate(),
                driver.getStatus(),
                driver.getCreatedAt()
        );
    }
}
