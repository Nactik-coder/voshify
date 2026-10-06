package com.voshify.catalog.facility.service;

import com.voshify.catalog.facility.database.posgress.entity.PricingRule;
import com.voshify.catalog.facility.database.posgress.entity.ServiceType;
import com.voshify.catalog.facility.database.posgress.entity.Store;
import com.voshify.catalog.facility.database.posgress.repository.PricingRuleRepository;
import com.voshify.catalog.facility.database.posgress.repository.ServiceTypeRepository;
import com.voshify.catalog.facility.database.posgress.repository.StoreRepository;
import com.voshify.catalog.facility.dto.StorePricingRuleDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StorePricingRuleService {

    private final PricingRuleRepository pricingRuleRepository;
    private final StoreRepository storeRepository;
    private final ServiceTypeRepository serviceTypeRepository;

    public List<StorePricingRuleDto> findByStoreId(UUID storeId) {
        return pricingRuleRepository.findByStore_Id(storeId).stream()
                .map(this::toDto)
                .toList();
    }

    public Optional<StorePricingRuleDto> findByStoreIdAndRuleId(UUID storeId, UUID ruleId) {
        return pricingRuleRepository.findByIdAndStore_Id(ruleId, storeId)
                .map(this::toDto);
    }

    @Transactional
    public StorePricingRuleDto create(UUID storeId, StorePricingRuleDto dto) {
        Store store = storeRepository.findById(storeId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Store not found"));

        ServiceType serviceType = serviceTypeRepository.findById(dto.getServiceTypeId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Service type not found"));

        PricingRule pricingRule = new PricingRule();
        pricingRule.setStore(store);
        pricingRule.setServiceType(serviceType);
        applyDtoToEntity(dto, pricingRule);

        return toDto(pricingRuleRepository.save(pricingRule));
    }

    @Transactional
    public StorePricingRuleDto update(UUID storeId, UUID ruleId, StorePricingRuleDto dto) {
        PricingRule existing = pricingRuleRepository.findByIdAndStore_Id(ruleId, storeId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pricing rule not found"));

        if (dto.getServiceTypeId() != null && !dto.getServiceTypeId().equals(existing.getServiceType().getId())) {
            ServiceType serviceType = serviceTypeRepository.findById(dto.getServiceTypeId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Service type not found"));
            existing.setServiceType(serviceType);
        }

        applyDtoToEntity(dto, existing);
        return toDto(pricingRuleRepository.save(existing));
    }

    @Transactional
    public void delete(UUID storeId, UUID ruleId) {
        if (!pricingRuleRepository.findByIdAndStore_Id(ruleId, storeId).isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pricing rule not found");
        }
        pricingRuleRepository.deleteById(ruleId);
    }

    private void applyDtoToEntity(StorePricingRuleDto dto, PricingRule entity) {
        entity.setMinWeight(dto.getMinWeight());
        entity.setMaxWeight(dto.getMaxWeight());
        entity.setPricePerBasket(dto.getPricePerBasket());
        entity.setPricePerUnit(dto.getPricePerUnit());
        entity.setExpress(dto.isExpress());
        entity.setValidFrom(dto.getValidFrom());
        entity.setValidTo(dto.getValidTo());
        entity.setActive(dto.isActive());
    }

    private StorePricingRuleDto toDto(PricingRule pricingRule) {
        StorePricingRuleDto dto = new StorePricingRuleDto();
        dto.setId(pricingRule.getId());
        dto.setStoreId(pricingRule.getStore() != null ? pricingRule.getStore().getId() : null);
        dto.setServiceTypeId(pricingRule.getServiceType() != null ? pricingRule.getServiceType().getId() : null);
        dto.setMinWeight(pricingRule.getMinWeight());
        dto.setMaxWeight(pricingRule.getMaxWeight());
        dto.setPricePerBasket(pricingRule.getPricePerBasket());
        dto.setPricePerUnit(pricingRule.getPricePerUnit());
        dto.setExpress(pricingRule.isExpress());
        dto.setValidFrom(pricingRule.getValidFrom());
        dto.setValidTo(pricingRule.getValidTo());
        dto.setActive(pricingRule.isActive());
        return dto;
    }
}
