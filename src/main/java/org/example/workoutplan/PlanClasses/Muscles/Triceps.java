package org.example.workoutplan.PlanClasses.Muscles;

public class Triceps implements MuscleInt {
    private Triceps() {}

    private static final Triceps instance = new Triceps();

    public static Triceps get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Triceps";
    }
}
