package com.voshify.ordering.database.posgress.repository;

import com.voshify.ordering.database.posgress.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
}
