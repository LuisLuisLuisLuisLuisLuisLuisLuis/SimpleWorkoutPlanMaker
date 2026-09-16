package org.example.workoutplan.PlanClasses.Muscles;

public class Biceps implements MuscleInt {

    private Biceps() {}

    private static final Biceps instance = new Biceps();

    public static Biceps get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Biceps";
    }
}

