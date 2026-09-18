package com.voshify.identity.user.database.posgress.repository;

import com.voshify.identity.user.database.posgress.entity.User;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User, Long>  {
    
    boolean existsByName(@NotBlank String name);

    Optional<User> findFirstByName(String userName);

    Long deleteByName(String userName);
}