
package com.fooddelivery.backend.service;

import com.fooddelivery.backend.dto.DriverProfileRequest;
import com.fooddelivery.backend.dto.DriverResponse;
import com.fooddelivery.backend.entity.DriverStatus;

public interface DriverService {

    DriverResponse createDriverProfile(
            DriverProfileRequest request,
            String email
    );

    DriverResponse getMyDriverProfile(String email);

    DriverResponse updateAvailability(
            DriverStatus status,
            String email
    );
}
