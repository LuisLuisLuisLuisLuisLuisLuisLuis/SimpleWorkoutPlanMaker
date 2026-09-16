package org.example.workoutplan.PlanClasses.Muscles;

public class Lats implements MuscleInt {
    private Lats() {}

    private static final Lats instance = new Lats();

    public static Lats get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Latissimus dorsi";
    }
}
