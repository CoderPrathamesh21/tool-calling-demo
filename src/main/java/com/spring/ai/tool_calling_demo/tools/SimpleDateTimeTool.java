package com.spring.ai.tool_calling_demo.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.context.i18n.LocaleContextHolder;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class SimpleDateTimeTool {

    private final Logger logger = LoggerFactory.getLogger(SimpleDateTimeTool.class);

    @Tool(description = "Get the current date and time in the user's time zone")
    public String getCurrentDateTime() {

        logger.info("Tool Calling");
        logger.info("Getting the current date and time in the user's time zone");
        return LocalDateTime.now()
                .atZone(LocaleContextHolder.getTimeZone().toZoneId())
                .toString();
    }

    @Tool(description = "Set an alarm for given time")
    void setAlarm(@ToolParam(description = "Time in ISO-8601 format") String time) {
        var localDateTime = LocalDateTime.parse(time, DateTimeFormatter.ISO_DATE_TIME);
        logger.info("Set an alarm for given time. {}", localDateTime);
    }
}
