package org.example.workoutplan.PlanClasses.Muscles;

public class SideDelt implements Muscle {
    private SideDelt() {}

    private static final SideDelt instance = new SideDelt();

    public static SideDelt get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Side delt";
    }
}
