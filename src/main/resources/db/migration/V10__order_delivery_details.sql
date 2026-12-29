ALTER TABLE order_request
    ADD COLUMN delivery_address TEXT,
    ADD COLUMN delivery_latitude DOUBLE PRECISION,
    ADD COLUMN delivery_longitude DOUBLE PRECISION,
    ADD COLUMN distance_km NUMERIC(8, 2);
