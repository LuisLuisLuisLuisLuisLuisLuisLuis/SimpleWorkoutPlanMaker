package org.example.workoutplan.PlanClasses.Muscles;

public class Calves implements MuscleInt {
    private Calves() {}

    private static final Calves instance = new Calves();

    public static Calves get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Calves";
    }
}
