package org.example.workoutplan.PlanClasses.Muscles;

public class UpperAbs implements Muscle {
    private UpperAbs() {}

    private static final UpperAbs instance = new UpperAbs();

    public static UpperAbs get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Upper abs";
    }
}
