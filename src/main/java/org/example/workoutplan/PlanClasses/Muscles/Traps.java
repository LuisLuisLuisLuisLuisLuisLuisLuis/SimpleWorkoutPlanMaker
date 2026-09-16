package org.example.workoutplan.PlanClasses.Muscles;

public class Traps implements MuscleInt {
    private Traps() {}

    private static final Traps instance = new Traps();

    public static Traps get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Traps";
    }
}
