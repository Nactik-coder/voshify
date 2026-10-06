package com.voshify.catalog.facility.service;

import com.voshify.catalog.facility.database.posgress.entity.ServiceType;
import com.voshify.catalog.facility.database.posgress.repository.ServiceTypeRepository;
import com.voshify.catalog.facility.dto.ServiceTypeDto;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ServiceTypeService {

    private final ServiceTypeRepository serviceTypeRepository;
    private final ModelMapper modelMapper;

    public List<ServiceTypeDto> findAll() {
        return serviceTypeRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public Optional<ServiceTypeDto> findById(UUID id) {
        return serviceTypeRepository.findById(id).map(this::toDto);
    }

    @Transactional
    public ServiceTypeDto save(ServiceTypeDto dto) {
        return toDto(serviceTypeRepository.save(toEntity(dto)));
    }

    @Transactional
    public void deleteById(UUID id) {
        serviceTypeRepository.deleteById(id);
    }

    public boolean existsById(UUID id) {
        return serviceTypeRepository.existsById(id);
    }

    public ServiceTypeDto toDto(ServiceType entity) {
        return modelMapper.map(entity, ServiceTypeDto.class);
    }

    public ServiceType toEntity(ServiceTypeDto dto) {
        return modelMapper.map(dto, ServiceType.class);
    }
}
