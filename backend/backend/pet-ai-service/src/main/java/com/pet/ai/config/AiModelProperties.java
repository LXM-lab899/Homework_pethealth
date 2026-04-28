package com.pet.ai.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@Data
@Component
@RefreshScope
@ConfigurationProperties(prefix = "ai")
public class AiModelProperties {
    private String baseUrl;
    private String apiKey;
    private String model;
    private Double temperature;
    private String systemPrompt;
}