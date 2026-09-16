package org.example.workoutplan.PlanClasses.Exercises.Legs.Glutes;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.MuscleInt;
import org.example.workoutplan.PlanClasses.Muscles.Glutes;

import java.util.List;

public class RvGluteLunge implements Exercise {
    @Override
    public List<MuscleInt> getSecondaryTargets() {
        return List.of();
    }

    @Override
    public String getName() {
        return "Reverse Lunge with elevated front foot";
    }

    @Override
    public String getDescription() {
        return "Perform a reverse lunge but elevate your front foot slightly (~10cm)";
    }

    @Override
    public List<MuscleInt> getPrimaryTargets() {
        return List.of(Glutes.get());
    }
}
