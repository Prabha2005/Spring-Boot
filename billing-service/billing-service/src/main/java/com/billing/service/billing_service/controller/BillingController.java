

package com.billing.service.billing_service.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/summary")
public class BillingController {

    @GetMapping
    public String getBillingSummary() {
        return "Total Due: ₹3,250.00, Last Payment: ₹1,000.00";
    }
}
