package org.example.workoutplan.PlanClasses.Exercises.Legs.Glutes;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.MuscleInt;
import org.example.workoutplan.PlanClasses.Muscles.Glutes;

import java.util.List;

public class RvSprinter implements Exercise {
    @Override
    public List<MuscleInt> getSecondaryTargets() {
        return List.of();
    }

    @Override
    public String getName() {
        return "Reverse sprinter lunge";
    }

    @Override
    public String getDescription() {
        return "Perform a reverse lunge but lean forward until your hands are at least as far forward as your toes. Then come back up.";
    }

    @Override
    public List<MuscleInt> getPrimaryTargets() {
        return List.of(Glutes.get());
    }
}
