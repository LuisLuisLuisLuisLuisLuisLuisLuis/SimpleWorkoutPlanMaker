package org.example.workoutplan.PlanClasses.Exercises.Upper.Pull;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.MuscleInt;
import org.example.workoutplan.PlanClasses.Muscles.*;

import java.util.List;

public class BWRow implements Exercise {
    @Override
    public List<MuscleInt> getSecondaryTargets() {
        return List.of(Brachioradialis.get(), Brachialis.get(), RearDelt.get());
    }

    @Override
    public String getName() {
        return "Bodyweight rows";
    }

    @Override
    public String getDescription() {
        return "Keeping your feet on the ground and your body in a straight line throughout, pull yourself to a bar, aiming to touch it with your chest, although touching is not needed.";
    }

    @Override
    public List<MuscleInt> getPrimaryTargets() {
        return List.of(Lats.get(), UpperBack_exclLats.get());
    }
}
