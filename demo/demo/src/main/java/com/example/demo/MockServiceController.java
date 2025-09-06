package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MockServiceController {

    @GetMapping("/loadbalanced/instance1")
    public String instance1() {
        return "Response from Mock Instance 1";
    }

    @GetMapping("/loadbalanced/instance2")
    public String instance2() {
        return "Response from Mock Instance 2";
    }
}
