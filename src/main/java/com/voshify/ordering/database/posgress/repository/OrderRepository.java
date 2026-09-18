package com.voshify.ordering.database.posgress.repository;

import com.voshify.ordering.database.posgress.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}