package com.advanced.mvc.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.advanced.mvc.repository.AppUserRepository;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

@RestController
public class ApplicationController {

    private final AppUserRepository userRepository;

    public ApplicationController(AppUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/about")
    public Map<String, Object> about() {
        return Map.of(
                "application", "MVC application",
                "access", "public",
                "description", "Public endpoint accessible without authentication"
        );
    }

    @GetMapping("/info")
    public Map<String, Object> info() {
        return Map.of(
                "application", "MVC application",
                "activeUsersSample", ThreadLocalRandom.current().nextInt(1, 50),
                "requestsPerMinuteSample", ThreadLocalRandom.current().nextInt(10, 500),
                "generatedAt", Instant.now().toString()
        );
    }

    @GetMapping("/admin")
    public Map<String, Object> admin() {
        return Map.of(
                "application", "MVC application",
                "role", "ADMIN",
                "totalUsers", userRepository.count(),
                "status", "OK"
        );
    }

    @GetMapping("/blocked-users")
    public List<BlockedUserResponse> blockedUsers() {
        Instant now = Instant.now();
        return userRepository.findAllByLockedUntilAfter(now).stream()
                .map(u -> new BlockedUserResponse(u.getEmail(), u.getLockedUntil()))
                .toList();
    }

    public record BlockedUserResponse(String email, Instant lockedUntil) {}
}