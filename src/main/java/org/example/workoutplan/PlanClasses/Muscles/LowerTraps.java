package org.example.workoutplan.PlanClasses.Muscles;

public class LowerTraps implements MuscleInt {
    private LowerTraps() {}

    private static final LowerTraps instance = new LowerTraps();

    public static LowerTraps get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Lower traps";
    }
}
