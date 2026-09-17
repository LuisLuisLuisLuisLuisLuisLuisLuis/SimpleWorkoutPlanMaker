package org.example.workoutplan.PlanClasses.Exercises;

import jakarta.persistence.*;
import org.example.workoutplan.PlanClasses.Muscles.Muscle;

import java.util.List;

@Entity()
public record Exercise (
        String name,
        String description,
        List<Muscle> primaryTargets,
        List<Muscle> secondaryTargets
) {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private static Long id;
}