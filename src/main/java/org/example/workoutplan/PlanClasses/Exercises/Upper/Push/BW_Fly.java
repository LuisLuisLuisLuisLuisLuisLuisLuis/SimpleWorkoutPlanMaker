package org.example.workoutplan.PlanClasses.Exercises.Upper.Push;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.Muscle;
import org.example.workoutplan.PlanClasses.Muscles.FrontDelt;
import org.example.workoutplan.PlanClasses.Muscles.Pecs;

import java.util.List;

public class BW_Fly implements Exercise {
    @Override
    public List<Muscle> getSecondaryTargets() {
        return List.of(FrontDelt.get());
    }

    @Override
    public String getName() {
        return "Bodyweight Fly";
    }

    @Override
    public String getDescription() {
        return "Hang rings from a bar. Hold them as if you were to do pushpus on them but instead, move your arms like you do in dumbbell flys.";
    }

    @Override
    public List<Muscle> getPrimaryTargets() {
        return List.of(Pecs.get());
    }
}
