package org.example.workoutplan.PlanClasses.Exercises.Upper.Push.Arms;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.Muscle;
import org.example.workoutplan.PlanClasses.Muscles.Triceps;

import java.util.List;

public class BWTricEx implements Exercise {
    @Override
    public List<Muscle> getSecondaryTargets() {
        return List.of();
    }

    @Override
    public String getName() {
        return "BW Triceps extensions";
    }

    @Override
    public String getDescription() {
        return "Find a low bar. Perform skullcrushers with your bodyweight, but lower down so that the bar clears your head, stretching the triceps more.";
    }

    @Override
    public List<Muscle> getPrimaryTargets() {
        return List.of(Triceps.get());
    }
}
