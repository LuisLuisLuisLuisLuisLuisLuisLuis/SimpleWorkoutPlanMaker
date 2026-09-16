package org.example.workoutplan.PlanClasses.Muscles;

public class Quads implements Muscle {
    private Quads() {}

    private static final Quads instance = new Quads();

    public static Quads get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Quads";
    }
}
