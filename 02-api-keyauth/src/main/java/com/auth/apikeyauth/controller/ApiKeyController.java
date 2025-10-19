package com.auth.apikeyauth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiKeyController {

    @GetMapping("/apikey")
    public String apiKeyAuth() {
        return "You logged in through API key.";
    }
}
