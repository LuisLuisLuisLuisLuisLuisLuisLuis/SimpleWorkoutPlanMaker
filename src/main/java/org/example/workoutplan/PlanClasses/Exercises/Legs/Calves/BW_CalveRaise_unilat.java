package org.example.workoutplan.PlanClasses.Exercises.Legs.Calves;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.MuscleInt;
import org.example.workoutplan.PlanClasses.Muscles.Calves;

import java.util.List;

public class BW_CalveRaise_unilat implements Exercise {
    @Override
    public List<MuscleInt> getSecondaryTargets() {
        return List.of();
    }

    @Override
    public String getName() {
        return "Bodyweight calve raises, unilateral";
    }

    @Override
    public String getDescription() {
        return "Perform bodyweight calve raises but standing on one leg.";
    }

    @Override
    public List<MuscleInt> getPrimaryTargets() {
        return List.of(Calves.get());
    }
}
