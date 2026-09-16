package org.example.workoutplan.PlanClasses.Exercises.Upper.Push;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.Muscle;
import org.example.workoutplan.PlanClasses.Muscles.FrontDelt;
import org.example.workoutplan.PlanClasses.Muscles.Pecs;
import org.example.workoutplan.PlanClasses.Muscles.UpperChest;

import java.util.List;

public class Fly_Upper implements Exercise {
    @Override
    public List<Muscle> getSecondaryTargets() {
        return List.of(FrontDelt.get());
    }

    @Override
    public String getName() {
        return "Flys, focus on upper chest";
    }

    @Override
    public String getDescription() {
        return "Perform flys, focusing on the upper chest.";
    }

    @Override
    public List<Muscle> getPrimaryTargets() {
        return List.of(Pecs.get(), UpperChest.get());
    }
}
