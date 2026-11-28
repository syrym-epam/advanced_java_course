package com.advanced.mvc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.advanced.mvc.entity.AppUser;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByEmailIgnoreCase(String email);
    List<AppUser> findAllByLockedUntilAfter(Instant now);
}