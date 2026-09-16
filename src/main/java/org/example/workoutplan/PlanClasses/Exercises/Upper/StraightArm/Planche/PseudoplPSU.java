package org.example.workoutplan.PlanClasses.Exercises.Upper.StraightArm.Planche;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.MuscleInt;
import org.example.workoutplan.PlanClasses.Muscles.FrontDelt;
import org.example.workoutplan.PlanClasses.Muscles.SerratusAnt;
import org.example.workoutplan.PlanClasses.Muscles.UpperChest;

import java.util.List;

public class PseudoplPSU implements Exercise {
    @Override
    public List<MuscleInt> getSecondaryTargets() {
        return List.of(UpperChest.get(), SerratusAnt.get());
    }

    @Override
    public String getName() {
        return "Pseudo planche pushups";
    }

    @Override
    public String getDescription() {
        return "Get into a planche lean and perform pushups.";
    }

    @Override
    public List<MuscleInt> getPrimaryTargets() {
        return List.of(FrontDelt.get());
    }
}
