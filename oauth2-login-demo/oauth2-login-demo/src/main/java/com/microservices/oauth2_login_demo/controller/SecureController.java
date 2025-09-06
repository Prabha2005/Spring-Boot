package com.microservices.oauth2_login_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
/*
@RestController
public class SecureController {

    @GetMapping("/secure")
    public String securedData() {
        return "🔐 Protected Data";
    }
}
*/
@RestController
public class SecureController {

    @GetMapping("/secure")
    public String secure() {
        return "You are authenticated with a locally generated JWT";
    }
}
