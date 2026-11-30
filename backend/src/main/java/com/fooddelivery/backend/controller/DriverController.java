
package com.fooddelivery.backend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.fooddelivery.backend.dto.DriverProfileRequest;
import com.fooddelivery.backend.dto.DriverResponse;
import com.fooddelivery.backend.service.DriverService;
import com.fooddelivery.backend.entity.DriverStatus;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/drivers")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @PostMapping("/profile")
    public ResponseEntity<DriverResponse> createDriverProfile(
            @Valid @RequestBody DriverProfileRequest request,
            Authentication authentication
    ) {
        DriverResponse response = driverService.createDriverProfile(
                request,
                authentication.getName()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/profile")
    public ResponseEntity<DriverResponse> getMyDriverProfile(
            Authentication authentication
    ) {
        DriverResponse response = driverService.getMyDriverProfile(
                authentication.getName()
        );

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/availability")
    public ResponseEntity<DriverResponse> updateAvailability(
        @RequestParam DriverStatus status,
        Authentication authentication
    ) {
    DriverResponse response = driverService.updateAvailability(
            status,
            authentication.getName()
    );

    return ResponseEntity.ok(response);
   }
}
