package com.advanced.mvc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.advanced.mvc.entity.OneTimeSecret;
import com.advanced.mvc.repository.OneTimeSecretRepository;

import java.util.Optional;
import java.util.UUID;

@Service
public class SecretService {

    private final OneTimeSecretRepository repository;

    public SecretService(OneTimeSecretRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public String createSecret(String secretText, String senderEmail) {
        String token = UUID.randomUUID().toString();
        OneTimeSecret entity = new OneTimeSecret();
        entity.setToken(token);
        entity.setSecretText(secretText);
        entity.setCreatedByEmail(senderEmail);
        repository.save(entity);
        return token;
    }

    @Transactional
    public Optional<String> consumeSecret(String token) {
        return repository.findById(token).map(entity -> {
            String text = entity.getSecretText();
            repository.delete(entity); // Removed immediately after one-time access
            return text;
        });
    }
}