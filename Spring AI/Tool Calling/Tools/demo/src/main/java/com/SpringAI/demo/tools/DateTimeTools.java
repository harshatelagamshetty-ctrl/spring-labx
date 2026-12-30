package com.SpringAI.demo.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DateTimeTools {
    Logger logger = LoggerFactory.getLogger(DateTimeTools.class);

    @Tool(description = "Get the current date and time in India, in ISO-8601 format")
    public String getCurrentDateTime(){
        logger.info("====TOOL CALLED FOR GETTING THE CURRENT TIME====");
        return LocalDateTime.now().toString();
    }

    @Tool(description ="Set an alarm after the specified number of minutes from now")
    public String setAlarm(
            @ToolParam(description = "Number of minutes from now") int minutes){
        LocalDateTime alarm = LocalDateTime.now().plusMinutes(minutes);
        logger.info("===TOOL CALLED FOR ALARM SETTING===");
        if(alarm.isBefore(LocalDateTime.now())){
            return "Past Timings cannot be accessed!!";
        }
        return "Alarm is set at "+alarm;
    }
}