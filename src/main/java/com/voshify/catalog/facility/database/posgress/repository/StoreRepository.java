package com.voshify.catalog.facility.database.posgress.repository;

import com.voshify.catalog.facility.database.posgress.entity.Store;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StoreRepository extends JpaRepository<Store, Long> {
}