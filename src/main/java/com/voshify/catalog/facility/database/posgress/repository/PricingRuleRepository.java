package com.voshify.catalog.facility.database.posgress.repository;

import com.voshify.catalog.facility.database.posgress.entity.PricingRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PricingRuleRepository extends JpaRepository<PricingRule, UUID> {

    List<PricingRule> findByStore_Id(UUID storeId);

    Optional<PricingRule> findByIdAndStore_Id(UUID id, UUID storeId);
}
