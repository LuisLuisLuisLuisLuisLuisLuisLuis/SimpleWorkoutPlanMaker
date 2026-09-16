package org.example.workoutplan.PlanClasses.Muscles;

public class FrontDelt implements Muscle {

    private FrontDelt() {}

    private static final FrontDelt instance = new FrontDelt();

    public static FrontDelt get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Front / anterior deltoid";
    }
}
