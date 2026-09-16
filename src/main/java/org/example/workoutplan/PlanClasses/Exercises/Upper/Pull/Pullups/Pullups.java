package org.example.workoutplan.PlanClasses.Exercises.Upper.Pull.Pullups;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.MuscleInt;
import org.example.workoutplan.PlanClasses.Muscles.Brachialis;
import org.example.workoutplan.PlanClasses.Muscles.Brachioradialis;
import org.example.workoutplan.PlanClasses.Muscles.Lats;

import java.util.List;

public class Pullups implements Exercise {
    @Override
    public List<MuscleInt> getSecondaryTargets() {
        return List.of(Brachialis.get(), Brachioradialis.get());
    }

    @Override
    public String getName() {
        return "Pullups";
    }

    @Override
    public String getDescription() {
        return "Pullups. Use an overhand grip. Start with straight arms at the bottom. Pull up until your chin clears the bar, then come down again.";
    }

    @Override
    public List<MuscleInt> getPrimaryTargets() {
        return List.of(Lats.get());
    }
}
