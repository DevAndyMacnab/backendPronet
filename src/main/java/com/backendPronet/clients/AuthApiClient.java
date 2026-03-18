package com.backendPronet.clients;

import com.backendPronet.dto.AuthRequest;
import com.backendPronet.dto.AuthResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpEntity;

@Component
public class AuthApiClient {

    private final RestTemplate restTemplate;
    
    @Value("${api.external.auth.url}")
    private String authApiUrl;

    public AuthApiClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public AuthResponse sendAuthRequest(AuthRequest requestPayload) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<AuthRequest> request = new HttpEntity<>(requestPayload);
        ResponseEntity<AuthResponse> response = restTemplate.postForEntity(authApiUrl, request, AuthResponse.class);
        return response.getBody();
    }
}
