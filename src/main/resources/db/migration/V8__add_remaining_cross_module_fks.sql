-- Foreign keys for pickup/delivery address references.
ALTER TABLE pickups
    ADD CONSTRAINT fk_pickups_address
        FOREIGN KEY (address_id)
            REFERENCES user_addresses(id);

ALTER TABLE deliveries
    ADD CONSTRAINT fk_deliveries_address
        FOREIGN KEY (address_id)
            REFERENCES user_addresses(id);
