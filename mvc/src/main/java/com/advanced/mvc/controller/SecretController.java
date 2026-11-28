package com.advanced.mvc.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.advanced.mvc.service.SecretService;

@Controller
@RequestMapping("/secrets")
@PreAuthorize("hasAuthority('STANDARD')")
public class SecretController {

    private final SecretService secretService;

    public SecretController(SecretService secretService) {
        this.secretService = secretService;
    }

    @GetMapping
    public String secretForm() {
        return "secrets/create";
    }

    @PostMapping
    public String createSecret(@RequestParam("secretText") String secretText,
                               Authentication authentication,
                               HttpServletRequest request,
                               Model model) {
        String token = secretService.createSecret(secretText, authentication.getName());
        String oneTimeUrl = ServletUriComponentsBuilder.fromRequestUri(request)
                .replacePath("/secrets/" + token)
                .build()
                .toUriString();
        model.addAttribute("secretLink", oneTimeUrl);
        return "secrets/created";
    }

    @GetMapping("/{token}")
    public String viewSecretOnce(@PathVariable("token") String token, Model model) {
        return secretService.consumeSecret(token)
                .map(text -> {
                    model.addAttribute("secretText", text);
                    return "secrets/view";
                })
                .orElse("secrets/not-found");
    }
}