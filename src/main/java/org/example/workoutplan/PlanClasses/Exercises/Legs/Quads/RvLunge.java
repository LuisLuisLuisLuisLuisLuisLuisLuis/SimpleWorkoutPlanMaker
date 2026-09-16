package org.example.workoutplan.PlanClasses.Exercises.Legs.Quads;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.Muscle;
import org.example.workoutplan.PlanClasses.Muscles.Glutes;
import org.example.workoutplan.PlanClasses.Muscles.Quads;

import java.util.List;

public class RvLunge implements Exercise {
    @Override
    public List<Muscle> getSecondaryTargets() {
        return List.of(Glutes.get());
    }

    @Override
    public String getName() {
        return "Reverse Lunge";
    }

    @Override
    public String getDescription() {
        return "Perform a lunge but step backwards instead of forwards.";
    }

    @Override
    public List<Muscle> getPrimaryTargets() {
        return List.of(Quads.get());
    }
}
