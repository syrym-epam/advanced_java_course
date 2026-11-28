package com.advanced.mvc.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "one_time_secrets")
public class OneTimeSecret {

    @Id
    private String token;

    @Column(nullable = false, length = 4000)
    private String secretText;

    @Column(nullable = false)
    private String createdByEmail;

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public String getSecretText() { return secretText; }
    public void setSecretText(String secretText) { this.secretText = secretText; }
    public String getCreatedByEmail() { return createdByEmail; }
    public void setCreatedByEmail(String createdByEmail) { this.createdByEmail = createdByEmail; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}