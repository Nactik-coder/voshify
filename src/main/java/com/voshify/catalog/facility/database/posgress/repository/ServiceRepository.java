package com.voshify.catalog.facility.database.posgress.repository;

import com.voshify.catalog.facility.database.posgress.entity.Services;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServiceRepository extends JpaRepository<Services, Long> {
}