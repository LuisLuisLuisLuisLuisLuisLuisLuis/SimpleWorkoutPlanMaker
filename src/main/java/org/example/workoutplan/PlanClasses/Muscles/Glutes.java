package org.example.workoutplan.PlanClasses.Muscles;

public class Glutes implements MuscleInt {
    private Glutes() {}

    private static final Glutes instance = new Glutes();

    public static Glutes get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Glutes";
    }
}
