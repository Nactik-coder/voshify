package com.voshify.identity.user.database.posgress.repository;


import java.util.UUID;
import com.voshify.identity.user.database.posgress.entity.UserAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserAddressRepository extends JpaRepository<UserAddress, UUID> {
}
