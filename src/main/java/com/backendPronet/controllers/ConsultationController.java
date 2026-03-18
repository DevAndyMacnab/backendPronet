package com.backendPronet.controllers;

import com.backendPronet.dto.ConsultationRequest;
import com.backendPronet.dto.ConsultationResponse;
import com.backendPronet.services.ConsultationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/consult")
@CrossOrigin(origins = "http://localhost:4200")
public class ConsultationController {

    private final ConsultationService consultationService;

    public ConsultationController(ConsultationService consultationService) {
        this.consultationService = consultationService;
    }

    @PostMapping
    public ConsultationResponse consult(@RequestHeader("Authorization") String token, @RequestBody ConsultationRequest request) {
        return consultationService.consult(token, request);
    }
}
