package com.example.bajaj_finserv.model;

public class SolutionRequest {
    private String query;
    private String accessToken; // If required by the API
    
    // Default constructor
    public SolutionRequest() {}
    
    // Constructor with query
    public SolutionRequest(String query) {
        this.query = query;
    }
    
    // Getters and Setters
    public String getQuery() {
        return query;
    }
    
    public void setQuery(String query) {
        this.query = query;
    }
    
    public String getAccessToken() {
        return accessToken;
    }
    
    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }
    
    @Override
    public String toString() {
        return "SolutionRequest{" +
                "query='" + query + '\'' +
                ", accessToken='" + (accessToken != null ? accessToken.substring(0, 10) + "..." : "null") +
                '}';
    }
}
