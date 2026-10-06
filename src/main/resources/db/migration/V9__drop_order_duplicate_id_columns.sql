-- customer_id and facility_id duplicated user_id/store_id. Removing them.
ALTER TABLE orders
    DROP CONSTRAINT IF EXISTS fk_orders_customer;

ALTER TABLE orders
    DROP CONSTRAINT IF EXISTS fk_orders_facility;

ALTER TABLE orders
    DROP COLUMN IF EXISTS customer_id;

ALTER TABLE orders
    DROP COLUMN IF EXISTS facility_id;
