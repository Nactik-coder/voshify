ALTER TABLE reviews
    ADD CONSTRAINT fk_review_order
        FOREIGN KEY (order_id)
            REFERENCES orders(id);
