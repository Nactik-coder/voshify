package com.voshify.catalog.facility.service;

import com.voshify.catalog.facility.database.posgress.entity.Services;
import com.voshify.catalog.facility.database.posgress.repository.ServiceRepository;
import com.voshify.catalog.facility.dto.ServiceDto;
import com.voshify.catalog.facility.dto.StoreDto;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServicesService {
    private final ServiceRepository serviceRepository;
    private final ModelMapper modelMapper;

    public List<ServiceDto> findAll() {
        return serviceRepository.findAll().stream()
                .map(this::toDto).toList();
    }

    public Optional<ServiceDto> findById(Long id) {
        return serviceRepository.findById(id).map(this::toDto);
    }


    @Transactional
    public ServiceDto save(ServiceDto serviceDto) {
        return toDto(serviceRepository.save(toEntity(serviceDto)));
    }

    public boolean existsById(Long id) {
        return serviceRepository.existsById(id);
    }

    @Transactional
    public void deleteById(Long id) {
        serviceRepository.deleteById(id);
    }

    public ServiceDto toDto(Services service) {
        return modelMapper.map(service, ServiceDto.class);
    }

    public Services toEntity(ServiceDto serviceDto) {
        return modelMapper.map(serviceDto, Services.class);
    }
}
