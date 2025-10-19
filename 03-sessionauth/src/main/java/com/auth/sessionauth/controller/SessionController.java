package com.auth.sessionauth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SessionController {

    @GetMapping("/hello")
    public String sessionHello() {
        return "logged in through SESSION-LOGIN";
    }

    @GetMapping("/check")
    public String check() {
        return "Checking the sessionid";
    }
}
