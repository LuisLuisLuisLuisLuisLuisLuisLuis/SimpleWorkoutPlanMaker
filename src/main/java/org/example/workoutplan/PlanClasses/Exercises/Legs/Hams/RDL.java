package org.example.workoutplan.PlanClasses.Exercises.Legs.Hams;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.MuscleInt;
import org.example.workoutplan.PlanClasses.Muscles.Glutes;
import org.example.workoutplan.PlanClasses.Muscles.Hams;
import org.example.workoutplan.PlanClasses.Muscles.LowerBack;

import java.util.List;

public class RDL implements Exercise {
    @Override
    public List<MuscleInt> getSecondaryTargets() {
        return List.of(LowerBack.get(), Glutes.get());
    }

    @Override
    public String getName() {
        return "RDL";
    }

    @Override
    public String getDescription() {
        return "Romanian Deadlift (RDL). Watch a technique guide for more information.";
    }

    @Override
    public List<MuscleInt> getPrimaryTargets() {
        return List.of(Hams.get());
    }
}
