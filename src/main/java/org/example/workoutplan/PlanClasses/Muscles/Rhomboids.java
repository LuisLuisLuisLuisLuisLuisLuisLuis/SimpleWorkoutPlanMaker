package org.example.workoutplan.PlanClasses.Muscles;

public class Rhomboids implements MuscleInt {
    private Rhomboids() {}

    private static final Rhomboids instance = new Rhomboids();

    public static Rhomboids get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Rhomboids";
    }
}
