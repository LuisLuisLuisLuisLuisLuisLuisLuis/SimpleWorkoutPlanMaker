package org.example.workoutplan.PlanClasses.Exercises.Upper.Push.Pushups;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.MuscleInt;
import org.example.workoutplan.PlanClasses.Muscles.FrontDelt;
import org.example.workoutplan.PlanClasses.Muscles.Pecs;
import org.example.workoutplan.PlanClasses.Muscles.Triceps;

import java.util.List;

public class Pushup_Pecs implements Exercise {
    @Override
    public List<MuscleInt> getSecondaryTargets() {
        return List.of(Triceps.get(), FrontDelt.get());
    }

    @Override
    public String getName() {
        return "Pushup";
    }

    @Override
    public String getDescription() {
        return "Perform pushups with at least shoulder wide hand placement. Keep the shoulder blades retracted throughout, exposing the pectoral muscles. Press using the chest.";
    }

    @Override
    public List<MuscleInt> getPrimaryTargets() {
        return List.of(Pecs.get());
    }
}
