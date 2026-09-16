package org.example.workoutplan.PlanClasses.Muscles;

public class Brachioradialis implements Muscle {

    private Brachioradialis() {}

    private static final Brachioradialis instance = new Brachioradialis();

    public static Brachioradialis get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Brachioradialis";
    }
}
