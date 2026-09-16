package org.example.workoutplan.PlanClasses.Exercises.Upper.Corrective;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.MuscleInt;
import org.example.workoutplan.PlanClasses.Muscles.LowerTraps;
import org.example.workoutplan.PlanClasses.Muscles.RotatorCuff;

import java.util.List;

public class AD implements Exercise {
    @Override
    public List<MuscleInt> getSecondaryTargets() {
        return List.of();
    }

    @Override
    public String getName() {
        return "Angels and Devils";
    }

    @Override
    public String getDescription() {
        return "Perform snow angels but lying on your belly instead. Let the hands touch at the top and also behind your back.";
    }

    @Override
    public List<MuscleInt> getPrimaryTargets() {
        return List.of(RotatorCuff.get(), LowerTraps.get());
    }
}
