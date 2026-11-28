package com.advanced.mvc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.advanced.mvc.entity.OneTimeSecret;

public interface OneTimeSecretRepository extends JpaRepository<OneTimeSecret, String> {
}