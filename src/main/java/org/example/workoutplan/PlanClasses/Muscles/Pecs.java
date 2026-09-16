package org.example.workoutplan.PlanClasses.Muscles;

public class Pecs implements MuscleInt {
    private Pecs() {}

    private static final Pecs instance = new Pecs();

    public static Pecs get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Chest / Pectoralis muscles";
    }
}
