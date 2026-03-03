package com.natalieadiv.planttracker.service;

import com.natalieadiv.planttracker.entity.Plant;
import com.natalieadiv.planttracker.repository.PlantRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlantService {
    private final PlantRepository plantRepository;

    /* ***  Constructor Injection *** *
    Instead of writing @Autowired above the plantRepository variable, we used a Constructor.
    This makes the code easier to test (Unit Testing), and ensures that the Service will never
    be created without the Repository it needs (Immutable field).(Edited)Restore original
     */
    public PlantService(PlantRepository plantRepository) {
        this.plantRepository = plantRepository;
    }

    public List<Plant> getAllPlants() {
        return plantRepository.findAll();
    }

    public Plant addPlant(Plant plant) {
        return plantRepository.save(plant);
    }

    /*
    * Only suitable for use with small amounts of data
    * */
    public List<Plant> getThirstyPlants() {
        LocalDate today = LocalDate.now();

        // Pull out all the plants (in small quantities this is negligible)
        List<Plant> allPlants = plantRepository.findAll();

        // Filter out those whose watering time has come
        return allPlants.stream()
                .filter(plant -> isThirsty(plant, today))
                .collect(Collectors.toList());
    }

    private boolean isThirsty(Plant plant, LocalDate today) {
        if (plant.getLastWatered() == null) return true;

        // Calculation of last irrigation date + interval
        LocalDate nextWateringDate = plant.getLastWatered().plusDays(plant.getWateringIntervalDays());

        // The plant is thirsty if "today" is on or after the watering date.
        return !today.isBefore(nextWateringDate);
    }

    /**
     * Creates a new Plant object and saves it to the database.
     */
    @Transactional
    public Plant createAndSavePlant(String name, String species, String location, LocalDate lastWatered, Integer interval) {
        // Creating the instance using the constructor
        Plant plant = new Plant(name, lastWatered, interval);

        // Setting additional fields
        plant.setSpecies(species);
        plant.setLocation(location);

        // Saving to database and returning the saved entity (with its generated ID)
        return plantRepository.save(plant);
    }
}
