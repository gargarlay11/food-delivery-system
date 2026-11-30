ALTER TABLE orders
ADD COLUMN driver_id BIGINT NULL;

ALTER TABLE orders
ADD CONSTRAINT fk_orders_driver
FOREIGN KEY (driver_id)
REFERENCES drivers(id);