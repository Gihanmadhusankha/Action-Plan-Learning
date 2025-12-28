package com.example.geminiAPI.config;

import com.google.genai.Client;
import lombok.Builder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Builder
public class GeminiConfig {

    @Bean
    public Client client() {
        // Retrieve the API key from the environment variable
        String apiKey = System.getenv("GOOGLE_API_KEY");

        if (apiKey == null || apiKey.isEmpty()) {
            throw new IllegalStateException("API key must be set in the environment variable GOOGLE_API_KEY");
        }

        // Initialize the Client with the API key

        return Client.builder().apiKey(apiKey).build();
    }
}