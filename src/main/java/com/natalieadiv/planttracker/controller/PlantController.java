package com.natalieadiv.planttracker.controller;

import com.natalieadiv.planttracker.entity.Plant;
import com.natalieadiv.planttracker.service.PlantService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plants")
public class PlantController {
    private final PlantService  plantService;

    public PlantController(PlantService plantService) {
        this.plantService = plantService;
    }

    @GetMapping
    public List<Plant> getAllPlants() {
        return plantService.getAllPlants();
    }

    @PostMapping
    public Plant createPlant(@Valid @RequestBody Plant plant) {
        /*@RequestBody tells Spring to transform the JSON that comes in the request into a Plant object.*/

        return plantService.addPlant(plant);
    }
}
