package org.example.workoutplan.PlanClasses.Muscles;

public class Hams implements MuscleInt {

    private Hams() {}

    private static final Hams instance = new Hams();

    public static Hams get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Hamstrings";
    }
}
