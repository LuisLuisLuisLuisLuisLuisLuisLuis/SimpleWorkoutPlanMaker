package org.example.workoutplan.PlanClasses.Muscles;

public class RearDelt implements MuscleInt {
    private RearDelt() {}

    private static final RearDelt instance = new RearDelt();

    public static RearDelt get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Read deltoid";
    }
}
