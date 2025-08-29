package com.example.auth.repository;

import com.example.auth.entity.AuthEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AuthUserRepository extends JpaRepository<AuthEntity, Long> {
    Optional<AuthEntity> findByUsername(String username);
    Optional<AuthEntity> findByEmail(String email);
}
