
CREATE TABLE drivers (
    id BIGINT NOT NULL AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    phone_number VARCHAR(20) NOT NULL,
    vehicle_type VARCHAR(50) NOT NULL,
    vehicle_plate VARCHAR(30) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'OFFLINE',
    created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,

    PRIMARY KEY (id),

    CONSTRAINT uk_drivers_user UNIQUE (user_id),
    CONSTRAINT uk_drivers_vehicle_plate UNIQUE (vehicle_plate),

    CONSTRAINT fk_drivers_user
        FOREIGN KEY (user_id) REFERENCES users(id)
);
