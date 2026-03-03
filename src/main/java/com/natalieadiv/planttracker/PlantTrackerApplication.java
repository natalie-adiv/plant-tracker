package com.natalieadiv.planttracker;

import com.natalieadiv.planttracker.entity.Plant;
import com.natalieadiv.planttracker.repository.PlantRepository;
import com.natalieadiv.planttracker.service.PlantService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class PlantTrackerApplication {

    public static void main(String[] args) {
        SpringApplication.run(PlantTrackerApplication.class, args);
    }

    /*
    * CommandLineRunner is a Spring Boot interface that runs the code within it
    * immediately after the Application Context has fully loaded, but before the
    * application starts receiving requests.
    * */
    @Bean
    public CommandLineRunner initDatabase(PlantRepository repository) {
        return args -> {
            // Check if the database is empty to avoid duplicate entries on every restart
            if (repository.count() == 0) {
                System.out.println("--- Initializing Permanent Database (PostgreSQL) ---");

                // Creating a new plant instance
                // Using the 3-parameter constructor: name, lastWatered, wateringIntervalDays
                Plant monstera = new Plant("Monstera Deliciosa", LocalDate.now().minusDays(2), 5);

                // Setting optional fields
                monstera.setSpecies("Araceae");
                monstera.setLocation("Balcony");

                // Persisting to PostgreSQL
                repository.save(monstera);

                System.out.println("Successfully saved: " + monstera.getName());
            }
            else {
                System.out.println("Database already has data. Skipping initialization.");
            }
        };
    }

    /*
    * Turns the application into a small CLI tool that accepts parameters from the terminal.
    * This method is invoked only when the application is run from the terminal.
    * */
    @Bean
    public CommandLineRunner run(PlantService plantService, ConfigurableApplicationContext context) {
        return args -> {
            // Check if arguments were provided via the terminal
            // Expected format: <name> <species> <location> <interval>
            if (args.length >= 2) {
                System.out.println("--- CLI Mode: Processing Arguments ---");

                try {
                    String name = args[0];
                    String species = (args.length > 1) ? args[1] : "Unknown";
                    String location = (args.length > 2) ? args[2] : "Unknown";

                    // Parsing the interval, defaulting to 7 if parsing fails or not provided
                    Integer interval = (args.length > 3) ? Integer.parseInt(args[3]) : 7;

                    // Using the service function created earlier
                    plantService.createAndSavePlant(name, species, location, LocalDate.now(), interval);

                    System.out.println("Successfully added " + name + " to database via CLI.");
                }
                catch (NumberFormatException e) {
                    System.err.println("Error processing CLI arguments: " + e.getMessage());
                }
                finally {
                    // This will trigger a graceful shutdown of the Spring Context
                    // It closes DB connections and stops background threads
                    System.out.println("Closing application context...");
                    context.close();
                }
            }
            else {
                System.out.println("--- No CLI arguments provided. Running in standard mode. ---");
                System.out.println("Usage: ./gradlew bootRun --args='\"Fern\" \"Indoor\" \"Balcony\" 5'");
            }
        };
    }
}
