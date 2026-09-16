package org.example.workoutplan.PlanClasses.Exercises.Upper.Pull;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.Muscle;
import org.example.workoutplan.PlanClasses.Muscles.*;

import java.util.List;

public class BBRow implements Exercise {
    @Override
    public List<Muscle> getSecondaryTargets() {
        return List.of(LowerBack.get(), RearDelt.get(), Brachialis.get(), Brachioradialis.get());
    }

    @Override
    public String getName() {
        return "Bent over barbell rows";
    }

    @Override
    public String getDescription() {
        return "Bend over as far as is comfortable for the exercise. Row with a barbell, keeping your back straight.";
    }

    @Override
    public List<Muscle> getPrimaryTargets() {
        return List.of(Lats.get(), UpperBack_exclLats.get());
    }
}
