package com.example.bajaj_finserv.model;

public class WebhookResponse {
    private String webhook; // or webhookUrl
    private String accessToken;
    
    // Constructors
    public WebhookResponse() {}
    
    // Getters and Setters
    public String getWebhook() {
        return webhook;
    }
    
    public void setWebhook(String webhook) {
        this.webhook = webhook;
    }
    
    public String getAccessToken() {
        return accessToken;
    }
    
    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }
    
    @Override
    public String toString() {
        return "WebhookResponse{" +
                "webhook='" + webhook + '\'' +
                ", accessToken='" + (accessToken != null ? accessToken.substring(0, 20) + "..." : "null") +
                '}';
    }
}
