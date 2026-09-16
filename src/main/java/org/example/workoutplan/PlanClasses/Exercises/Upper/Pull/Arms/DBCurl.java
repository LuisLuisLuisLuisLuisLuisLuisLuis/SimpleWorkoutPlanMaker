package org.example.workoutplan.PlanClasses.Exercises.Upper.Pull.Arms;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.Muscle;
import org.example.workoutplan.PlanClasses.Muscles.Biceps;

import java.util.List;

public class DBCurl implements Exercise {
    @Override
    public List<Muscle> getSecondaryTargets() {
        return List.of();
    }

    @Override
    public String getName() {
        return "DB bicep curl";
    }

    @Override
    public String getDescription() {
        return "Dumbbell bicep curl. Keep hands supinated throughout.";
    }

    @Override
    public List<Muscle> getPrimaryTargets() {
        return List.of(Biceps.get());
    }
}
