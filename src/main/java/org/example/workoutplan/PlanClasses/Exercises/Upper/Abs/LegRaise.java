package org.example.workoutplan.PlanClasses.Exercises.Upper.Abs;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.MuscleInt;
import org.example.workoutplan.PlanClasses.Muscles.LowerAbs;

import java.util.List;

public class LegRaise implements Exercise {
    @Override
    public List<MuscleInt> getSecondaryTargets() {
        return List.of();
    }

    @Override
    public String getName() {
        return "Leg / Knee raises";
    }

    @Override
    public String getDescription() {
        return "Hang from a bar and raise your straight legs up. To make it easier, only raise your knees up. At the top, your hips should be bent by at least 90 degrees.";
    }

    @Override
    public List<MuscleInt> getPrimaryTargets() {
        return List.of(LowerAbs.get());
    }
}
