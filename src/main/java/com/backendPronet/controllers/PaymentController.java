package com.backendPronet.controllers;

import com.backendPronet.dto.PaymentRequest;
import com.backendPronet.dto.PaymentResponse;
import com.backendPronet.services.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "http://localhost:4200")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public PaymentResponse createPayment(@RequestHeader("Authorization") String token, @RequestBody PaymentRequest request) {
        return paymentService.processPayment(token, request);
    }
}
