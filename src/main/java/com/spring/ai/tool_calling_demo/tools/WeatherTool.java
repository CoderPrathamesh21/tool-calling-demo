package com.spring.ai.tool_calling_demo.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.lang.reflect.ParameterizedType;
import java.util.Map;

@Service
public class WeatherTool {

    Logger logger = LoggerFactory.getLogger(WeatherTool.class);

    @Value("${weather.api.key}")
    private String weatherApiKey;

    private final RestClient restClient;

    public WeatherTool(RestClient restClient) {
        this.restClient = restClient;
    }

    @Tool(name = "getWeather", description = "Get current weather information")
    public String getWeather(@ToolParam(description = "City of weather") String city) {

        logger.info("Getting current weather information");
        var response = restClient
                .get()
                .uri(
                        builder -> builder
                                .path("/current.json")
                                .queryParam("key", weatherApiKey)
                                .queryParam("q", city)
                                .build()
                )
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Object>>() {
                });

        return response != null ? response.toString() : null;

    }

}
