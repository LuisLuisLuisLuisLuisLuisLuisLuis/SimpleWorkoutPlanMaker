package org.example.workoutplan.PlanClasses.Exercises.Upper.Push.Shoulders.SideDelt;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.MuscleInt;
import org.example.workoutplan.PlanClasses.Muscles.SideDelt;

import java.util.List;

public class DB_UprightRow implements Exercise {
    @Override
    public List<MuscleInt> getSecondaryTargets() {
        return List.of();
    }

    @Override
    public String getName() {
        return "Dumbbell upright rows";
    }

    @Override
    public String getDescription() {
        return "Hold a pair of dumbbells in front of your hips or slightly to the side. Pull them straight up to the level of your shoulders, then let them down. You can do this a bit explosively, but not extensively.";
    }

    @Override
    public List<MuscleInt> getPrimaryTargets() {
        return List.of(SideDelt.get());
    }
}
