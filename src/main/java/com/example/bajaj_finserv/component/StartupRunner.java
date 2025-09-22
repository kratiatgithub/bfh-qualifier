package com.example.bajaj_finserv.component;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import com.example.bajaj_finserv.service.WebhookService;
import com.example.bajaj_finserv.service.SqlSolutionService;

@Component
public class StartupRunner implements ApplicationRunner {
	 @Autowired
	    private WebhookService webhookService;
	    
	    @Autowired
	    private SqlSolutionService sqlSolutionService;
	    
	    @Override
	    public void run(ApplicationArguments args) throws Exception {
	        try {
	            System.out.println("Starting Bajaj Finserv Health Qualifier process...");
	            
	            // Step 1: Generate webhook
	            System.out.println("Step 1: Generating webhook...");
	            var response = webhookService.generateWebhook();
	            
	            if (response == null) {
	                throw new RuntimeException("Failed to generate webhook");
	            }
	            
	            System.out.println("Webhook URL received: " + response.getWebhook());
	            System.out.println("Access Token received");
	            
	            // Step 2: Solve SQL problem based on regNo
	            System.out.println("Step 2: Solving SQL problem...");
	            String finalQuery = sqlSolutionService.solveSqlProblem("REG12347");
	            System.out.println("Final SQL Query: " + finalQuery);
	            
	            // Step 3: Submit solution
	            System.out.println("Step 3: Submitting solution...");
	            webhookService.submitSolution(
	                response.getWebhook(),
	                response.getAccessToken(),
	                finalQuery
	            );
	            
	            System.out.println("Process completed successfully!");
	            
	        } catch (Exception e) {
	            System.err.println("Error during startup process: " + e.getMessage());
	            e.printStackTrace();
	        }
	    }
	

}
