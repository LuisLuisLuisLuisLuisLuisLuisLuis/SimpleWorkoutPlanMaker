package org.example.workoutplan.PlanClasses.Exercises.Upper.Corrective;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Muscles.MuscleInt;
import org.example.workoutplan.PlanClasses.Muscles.LowerBack;
import org.example.workoutplan.PlanClasses.Muscles.LowerTraps;
import org.example.workoutplan.PlanClasses.Muscles.RotatorCuff;

import java.util.List;

public class VW implements Exercise {
    @Override
    public List<MuscleInt> getSecondaryTargets() {
        return List.of(LowerBack.get());
    }

    @Override
    public String getName() {
        return "Vs and Ws";
    }

    @Override
    public String getDescription() {
        return "V: Bend at the hips until your upper body is almost parallel to the ground. Let your arms hang down. Then, lift your arms in front of you as high as you can while keeping them straight. Your upper body and arms should form a 'Y' shape at the top. Don't shrug your shoulders up but keep them down and back.\n" +
                "W: Bend at the hips until your upper body is almost parallel to the ground. Let your arms hang down. Then, lift your hands and arms up to form a 'W' shape with your head and hands until your hands are at the height of your head. At the top, your elbows should have a 90 degree bend and your palms should face your head.\n" +
                "First, perform a set of Vs, then perform a set of Ws.";
    }

    @Override
    public List<MuscleInt> getPrimaryTargets() {
        return List.of(RotatorCuff.get(), LowerTraps.get());
    }
}
