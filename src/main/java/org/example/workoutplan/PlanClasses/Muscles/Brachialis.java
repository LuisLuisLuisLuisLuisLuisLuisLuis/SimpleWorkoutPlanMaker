package org.example.workoutplan.PlanClasses.Muscles;

public class Brachialis implements MuscleInt {

    private Brachialis() {}

    private static final Brachialis instance = new Brachialis();

    public static Brachialis get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Brachialis";
    }

}
