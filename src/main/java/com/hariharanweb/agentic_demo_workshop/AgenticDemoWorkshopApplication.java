package com.hariharanweb.agentic_demo_workshop;

import com.hariharanweb.agentic_demo_workshop.services.HolidayService;
import com.hariharanweb.agentic_demo_workshop.services.LeaveService;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class AgenticDemoWorkshopApplication {

    public static void main(String[] args) {
        SpringApplication.run(AgenticDemoWorkshopApplication.class, args);
    }

//    @Bean
//    public List<ToolCallback> holidayTools(HolidayService holidayService) {
//        return List.of(ToolCallbacks.from(holidayService));
//    }
}
