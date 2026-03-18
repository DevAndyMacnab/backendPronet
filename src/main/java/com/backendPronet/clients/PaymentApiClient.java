package com.backendPronet.clients;

import com.backendPronet.dto.PaymentRequest;
import com.backendPronet.dto.PaymentResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpEntity;

@Component
public class PaymentApiClient {

    private final RestTemplate restTemplate;
    
    @Value("${api.external.payment.url}")
    private String paymentApiUrl;

    public PaymentApiClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public PaymentResponse sendPaymentRequest(String token, PaymentRequest requestPayload) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization","Bearer " + token);

        HttpEntity<PaymentRequest> request = new HttpEntity<>(requestPayload, headers);
        ResponseEntity<PaymentResponse> response = restTemplate.postForEntity(paymentApiUrl, request, PaymentResponse.class);
        return response.getBody();
    }
}
