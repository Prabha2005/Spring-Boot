package com.customer.service.customer_service.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/all")
public class CustomerController {
	@GetMapping
	public List<String> getAllCustomers() {
    // Simulate failure
    throw new RuntimeException("Service down");
    // return List.of("Lakshmi", "Arun", "Meena");
}
}