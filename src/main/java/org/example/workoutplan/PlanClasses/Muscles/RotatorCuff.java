package org.example.workoutplan.PlanClasses.Muscles;

public class RotatorCuff implements MuscleInt {
    private RotatorCuff() {}

    private static final RotatorCuff instance = new RotatorCuff();

    public static RotatorCuff get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Rotator cuff";
    }
}
