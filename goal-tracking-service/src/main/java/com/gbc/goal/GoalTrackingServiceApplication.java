package com.gbc.goal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class GoalTrackingServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(GoalTrackingServiceApplication.class, args);
    }
}