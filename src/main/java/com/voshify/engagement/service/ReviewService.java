package com.voshify.engagement.service;

import com.voshify.engagement.database.posgress.entity.Review;
import com.voshify.engagement.database.posgress.repository.ReviewRepository;
import com.voshify.engagement.dto.ReviewDto;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final ModelMapper modelMapper;

    public List<ReviewDto> findAll() {
        return reviewRepository.findAll().stream().map(this::toDto).toList();
    }

    public Optional<ReviewDto> findById(UUID id) {
        return reviewRepository.findById(id).map(this::toDto);
    }

    @Transactional
    public ReviewDto save(ReviewDto reviewDto) {
        return toDto(reviewRepository.save(toEntity(reviewDto)));
    }

    public boolean existsById(UUID id) {
        return reviewRepository.existsById(id);
    }

    @Transactional
    public void deleteById(UUID id) {
        reviewRepository.deleteById(id);
    }

    public ReviewDto toDto(Review review) {
        return modelMapper.map(review, ReviewDto.class);
    }

    public Review toEntity(ReviewDto reviewDto) {
        return modelMapper.map(reviewDto, Review.class);
    }
}
