package com.gateway.api_gateway.controller;

import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/fallback")
public class FallbackController {

    @GetMapping("/customer")
    public Mono<String> customerFallback() {
        return Mono.just("⚠️ Customer Service is currently unavailable. Please try again later.");
    }

    @GetMapping("/billing")
    public Mono<String> billingFallback() {
        return Mono.just("⚠️ Billing Service is currently down. Please try again soon.");
    }
}
