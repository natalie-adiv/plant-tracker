package com.natalieadiv.planttracker;

import com.natalieadiv.planttracker.service.PlantService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

public class ManualTrigger {
    public static void main(String[] args) {
        // Start the Spring context manually
        ConfigurableApplicationContext context = SpringApplication.run(PlantTrackerApplication.class, args);
    }


}
