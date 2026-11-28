package com.advanced.mvc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.advanced.mvc.service.BruteForceLoginHandler;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final BruteForceLoginHandler bruteForceLoginHandler;

    public SecurityConfig(BruteForceLoginHandler bruteForceLoginHandler) {
        this.bruteForceLoginHandler = bruteForceLoginHandler;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/about", "/login", "/css/**", "/js/**").permitAll()
                .requestMatchers("/info").hasAuthority("VIEW_INFO")
                .requestMatchers("/admin", "/blocked-users").hasAuthority("VIEW_ADMIN")
                .requestMatchers("/secrets/**").hasAuthority("STANDARD")
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .usernameParameter("email")
                .passwordParameter("password")
                .successHandler(bruteForceLoginHandler)
                .failureHandler(bruteForceLoginHandler)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }
}