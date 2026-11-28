package com.advanced.mvc.service;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.advanced.mvc.repository.AppUserRepository;

import java.io.IOException;
import java.time.Duration;
import java.time.Instant;

@Component
public class BruteForceLoginHandler implements AuthenticationFailureHandler, AuthenticationSuccessHandler {

    private static final int MAX_ATTEMPTS = 3;
    private static final Duration LOCK_DURATION = Duration.ofMinutes(5);

    private final AppUserRepository userRepository;

    public BruteForceLoginHandler(AppUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public void onAuthenticationFailure(HttpServletRequest request,
                                        HttpServletResponse response,
                                        AuthenticationException exception) throws IOException, ServletException {
        String email = request.getParameter("email");
        if (email != null && !email.isBlank()) {
            userRepository.findByEmailIgnoreCase(email.trim()).ifPresent(user -> {
                Instant now = Instant.now();
                // If an earlier lock expired, start fresh from 0
                if (user.getLockedUntil() != null && !now.isBefore(user.getLockedUntil())) {
                    user.setLockedUntil(null);
                    user.setFailedAttempts(0);
                }

                int attempts = user.getFailedAttempts() + 1;
                if (attempts >= MAX_ATTEMPTS) {
                    user.setFailedAttempts(0);
                    user.setLockedUntil(now.plus(LOCK_DURATION));
                } else {
                    user.setFailedAttempts(attempts);
                }
                userRepository.save(user);
            });
        }

        boolean locked = exception instanceof org.springframework.security.authentication.LockedException;
        response.sendRedirect(locked ? "/login?locked" : "/login?error");
    }

    @Override
    @Transactional
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {
        userRepository.findByEmailIgnoreCase(authentication.getName()).ifPresent(user -> {
            user.setFailedAttempts(0);
            user.setLockedUntil(null);
            userRepository.save(user);
        });
        response.sendRedirect("/info");
    }
}