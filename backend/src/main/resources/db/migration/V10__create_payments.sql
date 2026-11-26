
CREATE TABLE payments (
    id BIGINT NOT NULL AUTO_INCREMENT,
    order_id BIGINT NOT NULL,

    payment_method VARCHAR(30) NOT NULL,
    payment_status VARCHAR(30) NOT NULL,

    amount DECIMAL(10, 2) NOT NULL,
    currency VARCHAR(3) NOT NULL DEFAULT 'THB',

    payment_provider VARCHAR(50),
    provider_payment_id VARCHAR(150),
    idempotency_key VARCHAR(100),

    failure_reason VARCHAR(500),

    paid_at DATETIME(6),
    created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,

    PRIMARY KEY (id),

    CONSTRAINT uk_payments_provider_payment_id
        UNIQUE (provider_payment_id),

    CONSTRAINT uk_payments_idempotency_key
        UNIQUE (idempotency_key),

    CONSTRAINT fk_payments_order
        FOREIGN KEY (order_id) REFERENCES orders(id)
);
