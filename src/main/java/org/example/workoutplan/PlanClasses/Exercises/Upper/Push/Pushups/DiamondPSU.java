package org.example.workoutplan.PlanClasses.Exercises.Upper.Push.Pushups;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.Muscle;
import org.example.workoutplan.PlanClasses.Muscles.FrontDelt;
import org.example.workoutplan.PlanClasses.Muscles.Pecs;
import org.example.workoutplan.PlanClasses.Muscles.Triceps;

import java.util.List;

public class DiamondPSU implements Exercise {
    @Override
    public List<Muscle> getSecondaryTargets() {
        return List.of(FrontDelt.get(), Pecs.get());
    }

    @Override
    public String getName() {
        return "Diamond pushups";
    }

    @Override
    public String getDescription() {
        return "Perform pushups. Place the hands as far together as is still comfortable and keep them at about chest level or slightly below.";
    }

    @Override
    public List<Muscle> getPrimaryTargets() {
        return List.of(Triceps.get());
    }
}
