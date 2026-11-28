package com.advanced.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // resolves src/main/resources/templates/login.html
    }

    @GetMapping("/logout")
    public String logoutPage() {
        return "logout"; // resolves src/main/resources/templates/logout.html
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/info";
    }

    @GetMapping("/secrets/create")
    public String secretCreatePage() {
        return "secrets/create"; 
    }

    @GetMapping("/secrets/created")
    public String secretCreatedPage() {
        return "secrets/created"; 
    }

    @GetMapping("/secrets/not-found")
    public String secretNotFoundPage() {
        return "secrets/not-found";
    }

    @GetMapping("/secrets/view")
    public String secretViewPage() {
        return "secrets/view";
    }

}