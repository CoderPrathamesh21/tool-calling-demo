package com.spring.ai.tool_calling_demo.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import java.util.List;

@Configuration
public class AIConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {
        return builder
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .defaultOptions(OllamaChatOptions.builder()
                        .model("llama3.1:latest")
                        .temperature(0.7)
                        .maxTokens(500)
                        .build())
        .build();
    }

    @Bean
    public RestClient  restClient(RestClient.Builder builder) {
        return builder
                .baseUrl("http://api.weatherapi.com/v1")
                .build();
    }
}
