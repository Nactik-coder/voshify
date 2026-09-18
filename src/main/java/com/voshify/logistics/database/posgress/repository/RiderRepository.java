package com.voshify.logistics.database.posgress.repository;

import com.voshify.logistics.database.posgress.entity.Rider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RiderRepository extends JpaRepository<Rider, Long> {
}