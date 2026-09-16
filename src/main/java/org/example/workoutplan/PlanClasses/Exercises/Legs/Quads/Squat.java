package org.example.workoutplan.PlanClasses.Exercises.Legs.Quads;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.MuscleInt;
import org.example.workoutplan.PlanClasses.Muscles.Glutes;
import org.example.workoutplan.PlanClasses.Muscles.Quads;

import java.util.List;

public class Squat implements Exercise {

    @Override
    public List<MuscleInt> getSecondaryTargets() {
        return List.of(Glutes.get());
    }

    @Override
    public String getName() {
        return "Squat";
    }

    @Override
    public String getDescription() {
        return "Squat. Watch technique guide for more information.";
    }

    @Override
    public List<MuscleInt> getPrimaryTargets() {
        return List.of(Quads.get());
    }
}
