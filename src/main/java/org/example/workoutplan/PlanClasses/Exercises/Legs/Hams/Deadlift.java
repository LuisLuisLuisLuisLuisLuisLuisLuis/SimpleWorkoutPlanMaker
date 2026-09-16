package org.example.workoutplan.PlanClasses.Exercises.Legs.Hams;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.Muscle;
import org.example.workoutplan.PlanClasses.Muscles.*;

import java.util.List;

public class Deadlift implements Exercise {
    @Override
    public List<Muscle> getSecondaryTargets() {
        return List.of(Quads.get(), LowerBack.get(), Traps.get());
    }

    @Override
    public String getName() {
        return "Deadlift";
    }

    @Override
    public String getDescription() {
        return "Deadlift. Watch a detailed technique guide for this.";
    }

    @Override
    public List<Muscle> getPrimaryTargets() {
        return List.of(Hams.get(), Glutes.get());
    }
}
