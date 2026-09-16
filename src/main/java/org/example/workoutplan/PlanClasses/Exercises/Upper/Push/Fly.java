package org.example.workoutplan.PlanClasses.Exercises.Upper.Push;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.MuscleInt;
import org.example.workoutplan.PlanClasses.Muscles.FrontDelt;
import org.example.workoutplan.PlanClasses.Muscles.Pecs;

import java.util.List;

public class Fly implements Exercise {
    @Override
    public List<MuscleInt> getSecondaryTargets() {
        return List.of(FrontDelt.get());
    }

    @Override
    public String getName() {
        return "Flys";
    }

    @Override
    public String getDescription() {
        return "Lie on a bench (alternatively on floor). Hold a pair of dumbells in front of you with almost straight arms. " +
                "Retract and pack your scapulas to expose the pectoral muscles. Turn your hands so that the insides face each other." +
                "With slightly bent arms, lower the dumbbells down to the sides, opening up the chest. Lower them as far down as is comfortable" +
                "Then bring them back up using the chest. It's not necessary to bring them up all the way.";
    }

    @Override
    public List<MuscleInt> getPrimaryTargets() {
        return List.of(Pecs.get());
    }
}
