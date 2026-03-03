package com.natalieadiv.planttracker.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;


@Entity
@Table(name = "plants")
@Getter
@Setter
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED) // Intended for JPA only
@AllArgsConstructor
public class Plant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "The plant name is required.")
    private String name;
    private String species;
    private String location;

    private LocalDate lastWatered;

    @Min(value = 1, message = "The frequency of watering must be at least once a day.")
    private int wateringIntervalDays;

    @Transient
    public LocalDate getNextWateringDate(){
        if(lastWatered == null)
            return null;
        return lastWatered.plusDays(wateringIntervalDays);
    }

    public Plant(String name, LocalDate lastWatered, int wateringIntervalDays) {
        this.name = name;
        this.lastWatered = lastWatered;
        this.wateringIntervalDays = wateringIntervalDays;
    }
}
