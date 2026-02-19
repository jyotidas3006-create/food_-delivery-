package com.userservice.repository;

import com.userservice.entity.User;
import com.userservice.type.AuthProviderType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User , Long> {
    public Optional<User> findByEmail(String email);
    public Optional<User> findByProviderIdAndProviderType(String providerID, AuthProviderType authProviderType);
    public Optional<User> findUserById(Long id);

}
