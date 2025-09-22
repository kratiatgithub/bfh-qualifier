package com.example.bajaj_finserv.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.example.bajaj_finserv.model.WebhookRequest;
import com.example.bajaj_finserv.model.WebhookResponse;
import com.example.bajaj_finserv.model.SolutionRequest;

@Service
public class WebhookService {
	@Value("${webhook.generate.url}")
    private String generateWebhookUrl;
    
    @Autowired
    private RestTemplate restTemplate;
    
    public WebhookResponse generateWebhook() {
        WebhookRequest request = new WebhookRequest(
            "John Doe", 
            "REG12347", 
            "john@example.com"
        );
        
        return restTemplate.postForObject(
            generateWebhookUrl, 
            request, 
            WebhookResponse.class
        );
    }
    
    public void submitSolution(String webhookUrl, String accessToken, String finalQuery) {
        SolutionRequest solution = new SolutionRequest(finalQuery);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", accessToken);
        
        HttpEntity<SolutionRequest> entity = new HttpEntity<>(solution, headers);
        
        restTemplate.postForObject(webhookUrl, entity, Void.class);
    }

}
