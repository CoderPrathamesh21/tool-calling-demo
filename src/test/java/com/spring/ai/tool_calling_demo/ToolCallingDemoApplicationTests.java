package com.spring.ai.tool_calling_demo;

import com.spring.ai.tool_calling_demo.tools.WeatherTool;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ToolCallingDemoApplicationTests {

    @Autowired
    private WeatherTool weatherTool;

    @Test
    void getWeatherTest() {
        var weather = weatherTool.getWeather("Mumbai");
        System.out.println(weather);
    }

}
