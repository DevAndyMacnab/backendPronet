package com.backendPronet.clients;

import com.backendPronet.dto.ConsultationRequest;
import com.backendPronet.dto.ConsultationResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpEntity;

@Component
public class ConsultationApiClient {

    private final RestTemplate restTemplate;
    
    @Value("${api.external.consultation.url}")
    private String consultationApiUrl;

    public ConsultationApiClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public ConsultationResponse sendConsultationRequest(String token, ConsultationRequest requestPayload) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization","Bearer " + token);

        HttpEntity<ConsultationRequest> request = new HttpEntity<>(requestPayload, headers);
        ResponseEntity<ConsultationResponse> response = restTemplate.postForEntity(consultationApiUrl, request, ConsultationResponse.class);
        return response.getBody();
    }
}
