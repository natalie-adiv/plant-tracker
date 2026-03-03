package com.natalieadiv.planttracker.repository;

import com.natalieadiv.planttracker.entity.Plant;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;


/*
* @DataJpaTest: Focuses only on JPA components. Creates a temporary database
* in memory that exists only for the duration of the test run and is deleted
* immediately afterwards.
* */
@DataJpaTest
public class PlantRepositoryTest {
    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private PlantRepository plantRepository;

    @Test
    public void shouldFindPlantsNeedingWater() {
        // Given: One thirsty plant and one recently watered plant

        LocalDate now = LocalDate.now();

        // Plant 1: Needs water (last watered 5 days ago, interval is 3 days)
        Plant thirstyPlant = new Plant("Adenium", now.minusDays(5), 3);
        entityManager.persist(thirstyPlant);

        // Plant 2: Happy plant (last watered today, interval is 3 days)
        Plant happyPlant = new Plant("Khat", now, 3);
        entityManager.persist(happyPlant);

        entityManager.flush(); // Ensure data is written to the in-memory DB

        // When: We query for thirsty plants
        List<Plant> result = plantRepository.findPlantsNeedingWater();

        // Then: Only the thirsty plant should be returned
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Adenium");
    }

    @Test
    @DisplayName("Should return only plants that passed their watering threshold")
    public void shouldFindThirstyPlants(){
        LocalDate now = LocalDate.now();
        Plant thirstyPlant = new Plant("Prickly heather", now.minusDays(10), 7);
        Plant hydratedPlant = new Plant("Bougainvillea", now.minusDays(1), 3);
        plantRepository.saveAll(List.of(thirstyPlant, hydratedPlant));

        List<Plant> thirstyPlants = plantRepository.findPlantsNeedingWater();
        assertThat(thirstyPlants).hasSize(1);
        assertThat(thirstyPlants.get(0).getName()).isEqualTo("Prickly heather");
    }
}