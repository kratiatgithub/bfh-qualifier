package com.example.bajaj_finserv;

import com.example.bajaj_finserv.model.WebhookRequest;
import com.example.bajaj_finserv.model.WebhookResponse;
import com.example.bajaj_finserv.model.SolutionRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class BajajFinservApplication implements CommandLineRunner {
    
    private static final Logger logger = LoggerFactory.getLogger(BajajFinservApplication.class);
    
    // FIXED URL - Changed "aipigw" to "apigw"
    private static final String API_BASE_URL = "https://bfhldevapigw.healthrx.co.in";
    
    private final RestTemplate restTemplate;

    public BajajFinservApplication(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public static void main(String[] args) {
        SpringApplication.run(BajajFinservApplication.class, args);
    }
    
    @Override
    public void run(String... args) throws Exception {
        logger.info("🚀 Starting Bajaj Finserv Health Qualifier process...");
        
        try {
            // Step 1: Generate webhook
            WebhookResponse webhookResponse = generateWebhook();
            System.out.println("📡 Webhook URL received: " + webhookResponse.getWebhook());
            System.out.println("🔑 Access Token received: " + (webhookResponse.getAccessToken() != null ? 
                        webhookResponse.getAccessToken().substring(0, 20) + "..." : "null"));
            
            // Store token for later use
            String accessToken = webhookResponse.getAccessToken();
            if (accessToken != null && !accessToken.isEmpty()) {
                logger.info("✅ Access Token stored successfully!");
                logger.info("📏 Token Length: {}", accessToken.length());
                
                // Step 2: Solve SQL problem
                String sqlQuery = solveSQLProblem();
                System.out.println("💾 Final SQL Query: " + sqlQuery);
                
                // Step 3: Submit solution using the access token
                submitSolution(sqlQuery, accessToken);
                System.out.println("✅ Process completed successfully!");
                
            } else {
                logger.warn("⚠️ No access token received from webhook generation");
            }
            
        } catch (Exception e) {
            logger.error("❌ Error in health qualifier process: {}", e.getMessage());
            e.printStackTrace();
        }
        
        // Don't restart - just log completion
        logger.info("🏁 Health Qualifier process finished. Application ready on port 8080");
        System.out.println("🌐 Visit http://localhost:8080 for your webhook endpoint");
    }
    
    /**
     * Generate webhook by sending POST request to the API
     */
    private WebhookResponse generateWebhook() throws Exception {
        // FIXED URL
        String url = API_BASE_URL + "/hiring/generateWebhook/JAVA";
        
        logger.info("📤 Generating webhook at: {}", url);
        
        // Step 1: Prepare request body
        WebhookRequest request = new WebhookRequest(
                "Krati Audichya",
                "0002CD221034",
                "kratiaudichya8@gmail.com"
        );

        // Step 2: Send POST request
        ResponseEntity<WebhookResponse> responseEntity = restTemplate.postForEntity(
                url,
                request,
                WebhookResponse.class
        );

        if (responseEntity.getStatusCode().is2xxSuccessful() && responseEntity.getBody() != null) {
            logger.info("✅ Webhook generation successful");
            return responseEntity.getBody();
        } else {
            throw new RuntimeException("Failed to generate webhook. Status: " + responseEntity.getStatusCode());
        }
    }
    
    /**
     * Solve the SQL problem (your business logic here)
     */
    private String solveSQLProblem() {
        // Your SQL solving logic - this is just an example
        String sqlQuery = "SELECT * FROM patients WHERE condition = 'specific_criteria'";
        logger.info("🧠 SQL problem solved: {}", sqlQuery);
        return sqlQuery;
    }
    
    /**
     * Submit the solution using the access token
     */
    private void submitSolution(String sqlQuery, String accessToken) throws Exception {
        // FIXED URL
        String submitUrl = API_BASE_URL + "/hiring/testWebhook/JAVA";
        
        logger.info("📤 Submitting solution to: {}", submitUrl);
        
        // Prepare the solution request
        SolutionRequest solutionRequest = new SolutionRequest();
        solutionRequest.setQuery(sqlQuery);
        // Set other required fields if needed
        
        // Create headers with Authorization token
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(accessToken); // Add Bearer token
        
        HttpEntity<SolutionRequest> entity = new HttpEntity<>(solutionRequest, headers);
        
        // Send POST request with authentication
        ResponseEntity<Void> response = restTemplate.exchange(
                submitUrl, 
                HttpMethod.POST, 
                entity, 
                Void.class
        );
        
        if (response.getStatusCode().is2xxSuccessful()) {
            logger.info("✅ Solution submitted successfully");
            System.out.println("🎉 Submission successful! Status: " + response.getStatusCode());
        } else {
            throw new RuntimeException("Failed to submit solution. Status: " + response.getStatusCode());
        }
    }
}