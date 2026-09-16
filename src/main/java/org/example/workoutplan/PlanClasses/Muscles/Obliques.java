package org.example.workoutplan.PlanClasses.Muscles;

public class Obliques implements MuscleInt {
    private Obliques() {}

    private static final Obliques instance = new Obliques();

    public static Obliques get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Obliques";
    }
}
