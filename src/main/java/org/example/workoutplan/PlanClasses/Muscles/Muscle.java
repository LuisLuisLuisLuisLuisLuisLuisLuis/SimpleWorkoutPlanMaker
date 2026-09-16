package org.example.workoutplan.PlanClasses.Muscles;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public record Muscle(String name) {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private static Long id;
}
