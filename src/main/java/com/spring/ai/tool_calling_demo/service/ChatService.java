package com.spring.ai.tool_calling_demo.service;

import com.spring.ai.tool_calling_demo.tools.SimpleDateTimeTool;
import com.spring.ai.tool_calling_demo.tools.WeatherTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient chatClient;
    private final WeatherTool  weatherTool;

    public ChatService(ChatClient chatClient, WeatherTool weatherTool) {
        this.chatClient = chatClient;
        this.weatherTool = weatherTool;
    }

    public String chat(String query) {
        return chatClient.prompt()
                .tools(new SimpleDateTimeTool(), weatherTool)
                .user(query).call().content();
    }
}
