package org.example.workoutplan.PlanClasses.Exercises.Legs.Calves;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.MuscleInt;

import java.util.List;

public class BW_CalveRaise implements Exercise {
    @Override
    public List<MuscleInt> getSecondaryTargets() {
        return List.of();
    }

    @Override
    public String getName() {
        return "";
    }

    @Override
    public String getDescription() {
        return "Stand on the edge of a stair or something similar. Stand on the ball of your feet so that your heels can drop down. Drop down your heels slowly. Pause at the bottom, then come back up. You don't need to come up so much that you stand on your toes. Lifting to a neutral position suffices.";
    }

    @Override
    public List<MuscleInt> getPrimaryTargets() {
        return List.of();
    }
}
