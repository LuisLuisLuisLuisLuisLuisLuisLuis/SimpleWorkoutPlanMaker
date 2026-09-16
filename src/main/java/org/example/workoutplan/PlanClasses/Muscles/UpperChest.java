package org.example.workoutplan.PlanClasses.Muscles;

public class UpperChest implements MuscleInt {
    private UpperChest() {}

    private static final UpperChest instance = new UpperChest();

    public static UpperChest get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Upper chest";
    }
}
