
package com.fooddelivery.backend.dto;

import java.time.LocalDateTime;

import com.fooddelivery.backend.entity.DriverStatus;

public class DriverResponse {

    private Long id;
    private String username;
    private String email;
    private String phoneNumber;
    private String vehicleType;
    private String vehiclePlate;
    private DriverStatus status;
    private LocalDateTime createdAt;

    public DriverResponse() {
    }

    public DriverResponse(
            Long id,
            String username,
            String email,
            String phoneNumber,
            String vehicleType,
            String vehiclePlate,
            DriverStatus status,
            LocalDateTime createdAt) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.vehicleType = vehicleType;
        this.vehiclePlate = vehiclePlate;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public String getVehiclePlate() {
        return vehiclePlate;
    }

    public DriverStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
