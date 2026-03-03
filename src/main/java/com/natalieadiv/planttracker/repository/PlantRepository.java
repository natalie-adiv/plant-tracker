package com.natalieadiv.planttracker.repository;

import com.natalieadiv.planttracker.entity.Plant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PlantRepository extends JpaRepository<Plant, Long> {
    // Custom query to find plants that need watering today or earlier
    // We use @Query to define the logic based on our nextWateringDate calculation
    //@Query("SELECT p FROM Plant p WHERE function('DATEADD', DAY, p.wateringIntervalDays, p.lastWatered) <= CURRENT_DATE")
    @Query("SELECT p FROM Plant p WHERE p.lastWatered <= (current_date - p.wateringIntervalDays day)")
    List<Plant> findPlantsNeedingWater();

    @Query("SELECT p FROM Plant p WHERE p.lastWatered <= :threshold")
    List<Plant> findThirstyPlants(@Param("threshold") LocalDate threshold);

    @Query(value = "SELECT * FROM plants WHERE last_watered + (watering_interval_days * INTERVAL '1 day') <= CURRENT_DATE", nativeQuery = true)
    List<Plant> findThirstyPlantsNative();
}