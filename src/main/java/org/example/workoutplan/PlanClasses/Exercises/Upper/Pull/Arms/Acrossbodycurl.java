package org.example.workoutplan.PlanClasses.Exercises.Upper.Pull.Arms;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.MuscleInt;
import org.example.workoutplan.PlanClasses.Muscles.Brachialis;
import org.example.workoutplan.PlanClasses.Muscles.Brachioradialis;

import java.util.List;

public class Acrossbodycurl implements Exercise {
    @Override
    public List<MuscleInt> getSecondaryTargets() {
        return List.of();
    }

    @Override
    public String getName() {
        return "DB across body curls";
    }

    @Override
    public String getDescription() {
        return "Stand with a pair of dumbbells in your hand. Touch the dumbbell to your upper chest on the opposite side. One rep is left + right side.";
    }

    @Override
    public List<MuscleInt> getPrimaryTargets() {
        return List.of(Brachioradialis.get(), Brachialis.get());
    }
}
